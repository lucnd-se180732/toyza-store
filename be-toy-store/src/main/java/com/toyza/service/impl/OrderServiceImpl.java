package com.toyza.service.impl;

import com.toyza.dto.request.BuyNowRequest;
import com.toyza.dto.request.OrderRequest;
import com.toyza.dto.response.OrderItemResponse;
import com.toyza.dto.response.OrderResponse;
import com.toyza.entity.*;
import com.toyza.enums.OrderStatus;
import com.toyza.enums.Status;
import com.toyza.enums.VoucherType;
import com.toyza.exception.ResourceNotFoundException;
import com.toyza.repository.*;
import com.toyza.service.interfaces.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final CartRepository cartRepository;
    private final VoucherRepository voucherRepository;
    private final OrderRepository orderRepository;
    private final ToysRepository toysRepository;
    private final UserRepository userRepository;


    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequest request, UUID userId) {
        Cart cart = cartRepository.findByUserIdForUpdate(userId)
                .orElseThrow(() -> new IllegalStateException("Cart not found"));

        Order order = createOrderInternal(
                cart.getUser(),
                new ArrayList<>(cart.getItems()),
                request
        );

        Order savedOrder = orderRepository.save(order);
        cart.getItems().clear();

        return mapToResponse(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrderById(UUID orderId, UUID userId) {

        Order order = orderRepository.findByIdAndUserId(orderId, userId)
                .orElseThrow(() ->
                        new IllegalStateException("Order not found or access denied"));

        return mapToResponse(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersByUser(UUID userId) {

        return orderRepository.findByUserIdOrderByOrderDateDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    @Override
    @Transactional
    public OrderResponse createOrderFromSelectedItems(OrderRequest request, UUID userId) {
        Cart cart = cartRepository.findByUserIdForUpdate(userId)
                .orElseThrow(() -> new IllegalStateException("Cart not found"));

        List<CartItem> selectedItems = cart.getItems().stream()
                .filter(i -> request.getCartItemIds().contains(i.getId()))
                .toList();

        Order order = createOrderInternal(
                cart.getUser(),
                selectedItems,
                request
        );

        Order savedOrder = orderRepository.save(order);

        cart.getItems().removeIf(
                i -> request.getCartItemIds().contains(i.getId())
        );

        return mapToResponse(savedOrder);
    }

    @Override
    @Transactional
    public OrderResponse buyNow(UUID userId, BuyNowRequest request) {

        if (request.getQuantity() == null || request.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        // Load user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));


        // Validate toy tồn tại
        Toys toy = toysRepository.findById(request.getToyId())
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Toy not found: " + request.getToyId()
                        ));

        // Pseudo CartItem (KHÔNG persist)
        CartItem pseudoItem = CartItem.builder()
                .toyId(toy.getId())
                .quantity(request.getQuantity())
                .build();

        // Convert BuyNowRequest → OrderRequest
        OrderRequest orderRequest = new OrderRequest();
        orderRequest.setRecipientName(request.getRecipientName());
        orderRequest.setPhoneNumber(request.getPhoneNumber());
        orderRequest.setAddress(request.getAddress());
        orderRequest.setVoucherCode(request.getVoucherCode());

        // Reuse core logic
        Order order = createOrderInternal(
                user,
                List.of(pseudoItem),
                orderRequest
        );

        Order savedOrder = orderRepository.save(order);
        return mapToResponse(savedOrder);
    }


    private Order createOrderInternal(
            User user,
            List<CartItem> cartItems,
            OrderRequest request
    ) {
        if (cartItems.isEmpty()) {
            throw new IllegalStateException("No cart items to checkout");
        }

        // Load toys
        Set<UUID> toyIds = cartItems.stream()
                .map(CartItem::getToyId)
                .collect(Collectors.toSet());

        Map<UUID, Toys> toyMap =
                toysRepository.findAllById(toyIds).stream()
                        .collect(Collectors.toMap(Toys::getId, t -> t));

        Order order = Order.builder()
                .user(user)
                .totalQuantity(0)
                .subtotalAmount(BigDecimal.ZERO)
                .discountAmount(BigDecimal.ZERO)
                .shippingFee(BigDecimal.ZERO)
                .finalAmount(BigDecimal.ZERO)
                .recipientName(request.getRecipientName())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .status(OrderStatus.CREATED)
                .build();

        List<OrderItem> orderItems = new ArrayList<>();

        BigDecimal subtotal = BigDecimal.ZERO;
        int totalQuantity = 0;

        for (CartItem cartItem : cartItems) {

            Toys toy = toyMap.get(cartItem.getToyId());
            if (toy == null) {
                throw new IllegalStateException("Toy not found: " + cartItem.getToyId());
            }

            BigDecimal unitPrice = toy.getPrice();
            BigDecimal totalPrice = unitPrice
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()))
                    .setScale(0, RoundingMode.DOWN);

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .toyId(toy.getId())
                    .toyName(toy.getName())
                    .quantity(cartItem.getQuantity())
                    .unitPrice(unitPrice)
                    .totalPrice(totalPrice)
                    .build();

            orderItems.add(orderItem);

            subtotal = subtotal.add(totalPrice);
            totalQuantity += cartItem.getQuantity();
        }

        order.setOrderItems(orderItems);
        order.setSubtotalAmount(subtotal);
        order.setTotalQuantity(totalQuantity);

        // Voucher
        if (request.getVoucherCode() != null) {
            applyVoucher(order, request.getVoucherCode());
        }

        order.setFinalAmount(
                order.getSubtotalAmount()
                        .subtract(order.getDiscountAmount())
                        .add(order.getShippingFee())
        );

        order.markPendingPayment();
        return order;
    }



    private void applyVoucher(Order order, String voucherCode) {

        Voucher voucher = voucherRepository.lockByCode(voucherCode)
                .orElseThrow(() -> new IllegalArgumentException("Voucher not found"));

        LocalDateTime now = LocalDateTime.now();

        if (voucher.getStatus() != Status.ACTIVE) {
            throw new IllegalStateException("Voucher inactive");
        }

        if (voucher.getStartDate() != null && now.isBefore(voucher.getStartDate())) {
            throw new IllegalStateException("Voucher not started");
        }

        if (voucher.getEndDate() != null && now.isAfter(voucher.getEndDate())) {
            throw new IllegalStateException("Voucher expired");
        }

        if (voucher.getUsageLimit() != null &&
                voucher.getUsedCount() >= voucher.getUsageLimit()) {
            throw new IllegalStateException("Voucher exhausted");
        }

        if (voucher.getMinOrderValue() != null &&
                order.getSubtotalAmount().compareTo(voucher.getMinOrderValue()) < 0) {
            throw new IllegalStateException("Order not eligible for voucher");
        }

        if (voucher.getMinQuantityItem() != null &&
                order.getTotalQuantity() < voucher.getMinQuantityItem()) {
            throw new IllegalStateException("Not enough items for voucher");
        }

        BigDecimal discount;

        if (voucher.getType() == VoucherType.PERCENTAGE) {
            discount = order.getSubtotalAmount()
                    .multiply(BigDecimal.valueOf(voucher.getDiscountPercentage()))
                    .divide(BigDecimal.valueOf(100), RoundingMode.DOWN);

            if (voucher.getMaxDiscountAmount() != null) {
                discount = discount.min(voucher.getMaxDiscountAmount());
            }
        } else {
            discount = voucher.getDiscountAmount();
        }

        // không cho giảm quá tiền hàng
        discount = discount.min(order.getSubtotalAmount());

        // snapshot vào order
        order.setVoucherCode(voucher.getCode());
        order.setVoucherType(voucher.getType());
        order.setVoucherDiscountAmount(discount);
        order.setDiscountAmount(discount);
        order.setMinOrderValueAtApply(voucher.getMinOrderValue());
        order.setMaxDiscountAmountAtApply(voucher.getMaxDiscountAmount());

        // increase usage
        voucher.setUsedCount(voucher.getUsedCount() + 1);
    }

    private OrderResponse mapToResponse(Order order) {

        return OrderResponse.builder()
                .orderId(order.getId())
                .status(order.getStatus())
                .totalQuantity(order.getTotalQuantity())
                .subtotalAmount(order.getSubtotalAmount())
                .discountAmount(order.getDiscountAmount())
                .shippingFee(order.getShippingFee())
                .finalAmount(order.getFinalAmount())
                .voucherCode(order.getVoucherCode())
                .voucherDiscountAmount(order.getVoucherDiscountAmount())
                .orderDate(order.getOrderDate())
                .items(
                        order.getOrderItems().stream()
                                .map(i -> OrderItemResponse.builder()
                                        .toyId(i.getToyId())
                                        .toyName(i.getToyName())
                                        .quantity(i.getQuantity())
                                        .totalPrice(i.getTotalPrice())
                                        .build())
                                .toList()
                )
                .build();
    }
}


