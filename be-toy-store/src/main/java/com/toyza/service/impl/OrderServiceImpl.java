package com.toyza.service.impl;

import com.toyza.dto.request.OrderRequest;
import com.toyza.dto.response.OrderResponse;
import com.toyza.service.interfacces.OrderService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {
    @Override
    public OrderResponse createOrder(OrderRequest request, UUID userId) {
        return null;
    }

    @Override
    public OrderResponse getOrderById(UUID orderId, UUID userId) {
        return null;
    }

    @Override
    public List<OrderResponse> getOrdersByUser(UUID userId) {
        return List.of();
    }
}
