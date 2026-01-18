package com.toyza.dto.response;

import com.toyza.enums.OrderStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
public class OrderResponse {

    private UUID orderId;
    private OrderStatus status;

    private Integer totalQuantity;

    private BigDecimal subtotalAmount;
    private BigDecimal discountAmount;
    private BigDecimal shippingFee;
    private BigDecimal finalAmount;

    private String voucherCode;
    private BigDecimal voucherDiscountAmount;

    private LocalDateTime orderDate;

    private List<OrderItemResponse> items;

}
