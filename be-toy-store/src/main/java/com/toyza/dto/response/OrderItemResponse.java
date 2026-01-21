package com.toyza.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Builder
public class OrderItemResponse {
    private UUID toyId;
    private String toyName;
    private Integer quantity;
    private BigDecimal totalPrice;
}
