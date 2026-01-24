package com.toyza.service.impl;

import com.toyza.dto.request.BuyNowRequest;
import com.toyza.dto.request.OrderRequest;
import com.toyza.service.result.VoucherValidationResult;
import com.toyza.service.result.OrderCreationResult;
import com.toyza.dto.response.OrderItemResponse;
import com.toyza.dto.response.OrderResponse;
import com.toyza.entity.*;
import com.toyza.enums.OrderStatus;
import com.toyza.exception.BusinessException;
import com.toyza.exception.ResourceNotFoundException;
import com.toyza.repository.*;
import com.toyza.service.interfaces.OrderService;
import com.toyza.service.interfaces.VoucherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;


@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final CartRepository cartRepository;
    private final VoucherService voucherService;
    private final OrderRepository orderRepository;
    private final ToysRepository toysRepository;
    private final UserRepository userRepository;


    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequest request, UUID userId) {
        Cart cart = cartRepository.findByUserIdForUpdate(userId)
                .orElseThrow(() -> new BusinessException("Cart not found"));

        OrderCreationResult result = createOrderInternal(
                cart.getUser(),
                new ArrayList<>(cart.getItems()),
                request
        );

        Order savedOrder = orderRepository.save(result.order());

        if (result.voucherResult() != null) {
            voucherService.applyVoucher(
                    result.voucherResult().voucher(),
                    userId,
                    savedOrder.getId(),
                    savedOrder.getSubtotalAmount()
            );
        }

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
                .orElseThrow(() -> new BusinessException("Cart not found"));

        List<CartItem> selectedItems = cart.getItems().stream()
                .filter(i -> request.getCartItemIds().contains(i.getId()))
                .toList();

        OrderCreationResult result = createOrderInternal(
                cart.getUser(),
                selectedItems,
                request
        );


        Order savedOrder = orderRepository.save(result.order());

        if (result.voucherResult() != null) {
            voucherService.applyVoucher(
                    result.voucherResult().voucher(),
                    userId,
                    savedOrder.getId(),
                    savedOrder.getSubtotalAmount()
            );
        }

        cart.getItems().removeIf(
                i -> request.getCartItemIds().contains(i.getId())
        );

        return mapToResponse(savedOrder);

    }

    @Override
    @Transactional
    public OrderResponse buyNow(UUID userId, BuyNowRequest request) {

        if (request.getQuantity() == null || request.getQuantity() <= 0) {
            throw new BusinessException("Quantity must be greater than 0");
        }

        // Load user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));


        // Validate toy tồn tại
        Toys toy = toysRepository.findById(request.getToyId())
                .orElseThrow(() ->
                        new BusinessException(
                                "Toy not found: " + request.getToyId()
                        ));

        // Pseudo CartItem (KHÔNG persist)
        CartItem pseudoItem = CartItem.builder()
                .toy(toy)
                .quantity(request.getQuantity())
                .build();

        // Convert BuyNowRequest → OrderRequest
        OrderRequest orderRequest = new OrderRequest();
        orderRequest.setRecipientName(request.getRecipientName());
        orderRequest.setPhoneNumber(request.getPhoneNumber());
        orderRequest.setAddress(request.getAddress());
        orderRequest.setVoucherCode(request.getVoucherCode());

        // Reuse core logic
        OrderCreationResult result = createOrderInternal(
                user,
                List.of(pseudoItem),
                orderRequest
        );

        Order savedOrder = orderRepository.save(result.order());

        if (result.voucherResult() != null) {
            voucherService.applyVoucher(
                    result.voucherResult().voucher(),
                    userId,
                    savedOrder.getId(),
                    savedOrder.getSubtotalAmount()
            );
        }

        return mapToResponse(savedOrder);

    }


    private OrderCreationResult createOrderInternal(
            User user,
            List<CartItem> cartItems,
            OrderRequest request
    ) {

        VoucherValidationResult voucherResult = null;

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

        // 1. Build order items + subtotal
        BigDecimal subtotal = BigDecimal.ZERO;
        int totalQuantity = 0;

        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem cartItem : cartItems) {
            Toys toy = cartItem.getToy();

            BigDecimal unitPrice = toy.getPrice();
            BigDecimal totalPrice = unitPrice
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()))
                    .setScale(0, RoundingMode.DOWN);

            orderItems.add(
                    OrderItem.builder()
                            .order(order)
                            .toyId(toy.getId())
                            .toyName(toy.getName())
                            .quantity(cartItem.getQuantity())
                            .unitPrice(unitPrice)
                            .totalPrice(totalPrice)
                            .build()
            );

            subtotal = subtotal.add(totalPrice);
            totalQuantity += cartItem.getQuantity();
        }

        order.setOrderItems(orderItems);
        order.setSubtotalAmount(subtotal);
        order.setTotalQuantity(totalQuantity);

        // 2. Voucher – chỉ gọi service
        if (request.getVoucherCode() != null) {

            voucherResult = voucherService.validateVoucher(
                    request.getVoucherCode(),
                    user.getId(),
                    subtotal,
                    totalQuantity
            );

            order.setDiscountAmount(voucherResult.discountAmount());
            order.setVoucherDiscountAmount(voucherResult.discountAmount());
            order.setFinalAmount(voucherResult.finalAmount());
            order.setVoucherCode(voucherResult.voucher().getCode());
        } else {
            order.setFinalAmount(subtotal);
        }

        order.markPendingPayment();
        return new OrderCreationResult(order, voucherResult);
    }

    @Transactional
    @Override
    public void onPaymentFailed(UUID orderId) {
        voucherService.rollbackVoucher(orderId);
        int updated = orderRepository.updateStatusIfPending(orderId, OrderStatus.CANCELLED);
        if (updated == 0) {
            log.warn("Skip payment success for order {}", orderId);
        }
    }

    @Override
    @Transactional
    public void onPaymentSuccess(UUID orderId) {
        int updated = orderRepository.updateStatusIfPending(
                orderId,
                OrderStatus.PAID
        );

        if (updated == 0) {
            log.warn("Skip payment success for order {}", orderId);
        }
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


