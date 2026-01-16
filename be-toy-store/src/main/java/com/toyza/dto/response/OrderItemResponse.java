package com.toyza.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public class OrderItemResponse {

    private UUID productId;

    private String productName;

    private int quantity;

    private BigDecimal unitPrice;

}
