package com.toyza.service.impl;

import com.toyza.dto.request.OrderRequest;
import com.toyza.dto.response.OrderItemResponse;
import com.toyza.dto.response.OrderResponse;
import com.toyza.entity.*;
import com.toyza.enums.OrderStatus;
import com.toyza.enums.Status;
import com.toyza.enums.VoucherType;
import com.toyza.repository.CartRepository;
import com.toyza.repository.OrderRepository;
import com.toyza.repository.ToysRepository;
import com.toyza.repository.VoucherRepository;
import com.toyza.service.interfacces.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final CartRepository cartRepository;
    private final VoucherRepository voucherRepository;
    private final OrderRepository orderRepository;
    private final ToysRepository toysRepository;

    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequest request, UUID userId) {
        // Load cart + lock
        Cart cart = cartRepository.findByUserIdForUpdate(userId)
                .orElseThrow(() -> new IllegalStateException("Cart not found"));

        if (cart.getItems().isEmpty()) {
            throw new IllegalStateException("Cart is empty");
        }

        Order order = Order.builder()
                .user(cart.getUser())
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

        // Snapshot CartItem → OrderItem
        for (CartItem cartItem : cart.getItems()) {

            Toys toy = toysRepository.findById(cartItem.getToyId())
                    .orElseThrow(() ->
                            new IllegalStateException(
                                    "Toy not found: " + cartItem.getToyId()
                            ));

            BigDecimal unitPrice = toy.getPrice();
            BigDecimal totalPrice =
                    unitPrice.multiply(BigDecimal.valueOf(cartItem.getQuantity()));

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

        // Apply voucher (optional)
        if (request.getVoucherCode() != null) {
            applyVoucher(order, request.getVoucherCode());
        }

        //  Final amount
        order.setFinalAmount(
                order.getSubtotalAmount()
                        .subtract(order.getDiscountAmount())
                        .add(order.getShippingFee())
        );

        //  Change state (business only)
        order.markPendingPayment();

        // Persist order
        Order savedOrder = orderRepository.save(order);

        //Clear cart
        cart.getItems().clear(); // orphanRemoval = true

        // Return response
        return mapToResponse(savedOrder);
    }

    @Override
    public OrderResponse getOrderById(UUID orderId, UUID userId) {
        return null;
    }

    @Override
    public List<OrderResponse> getOrdersByUser(UUID userId) {
        return List.of();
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


