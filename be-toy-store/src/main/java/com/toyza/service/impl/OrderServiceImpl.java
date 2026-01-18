package com.toyza.service.impl;

import com.toyza.dto.request.OrderRequest;
import com.toyza.dto.response.OrderItemResponse;
import com.toyza.dto.response.OrderResponse;
import com.toyza.entity.Cart;
import com.toyza.entity.Order;
import com.toyza.entity.OrderItem;
import com.toyza.entity.Voucher;
import com.toyza.enums.OrderStatus;
import com.toyza.enums.Status;
import com.toyza.enums.VoucherType;
import com.toyza.repository.CartRepository;
import com.toyza.repository.OrderRepository;
import com.toyza.repository.VoucherRepository;
import com.toyza.service.interfacces.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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

    @Override
    public OrderResponse createOrder(OrderRequest request, UUID userId) {
        // 1️⃣ Load cart + lock
        Cart cart = cartRepository.findByUserIdForUpdate(userId)
                .orElseThrow(() -> new IllegalStateException("Cart not found"));

        if (cart.getOrderItem().isEmpty()) {
            throw new IllegalStateException("Cart is empty");
        }

        // 2️⃣ Tính subtotal + quantity từ OrderItem trong cart
        BigDecimal subtotal = BigDecimal.ZERO;
        int totalQuantity = 0;

        for (OrderItem item : cart.getOrderItem()) {
            subtotal = subtotal.add(item.getTotalPrice());
            totalQuantity += item.getQuantity();
        }

        // 3️⃣ Tạo Order
        Order order = Order.builder()
                .user(cart.getUser())
                .totalQuantity(totalQuantity)
                .subtotalAmount(subtotal)
                .discountAmount(BigDecimal.ZERO)
                .shippingFee(BigDecimal.ZERO)
                .finalAmount(subtotal)
                .recipientName(request.getRecipientName())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .status(OrderStatus.CREATED)
                .build();

        // Chuyển OrderItem từ Cart → Order
        for (OrderItem item : cart.getOrderItem()) {
            item.setCart(null);
            item.setOrder(order);
        }

        order.setOrderItems(new ArrayList<>(cart.getOrderItem()));
        cart.getOrderItem().clear(); // orphanRemoval sẽ xóa relation cart_id

        // Apply voucher (optional)
        if (request.getVoucherCode() != null) {
            applyVoucher(order, request.getVoucherCode());
        }

        // Final amount
        order.setFinalAmount(
                order.getSubtotalAmount()
                        .subtract(order.getDiscountAmount())
                        .add(order.getShippingFee())
        );

        //  Chuyển trạng thái
        order.markPendingPayment();

        //  Persist order
        Order savedOrder = orderRepository.save(order);

        //  Trả response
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


