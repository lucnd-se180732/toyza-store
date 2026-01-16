package com.toyza.dto.response;

import com.toyza.dto.request.OrderItemRequest;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class OrderResponse {

    private UUID id;

    private BigDecimal totalAmount;

    private String status;

    private List<OrderItemRequest> items;

}
