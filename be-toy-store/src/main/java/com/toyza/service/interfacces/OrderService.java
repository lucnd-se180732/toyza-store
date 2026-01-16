package com.toyza.service.interfacces;

import com.toyza.dto.request.OrderRequest;
import com.toyza.dto.response.OrderResponse;

import java.util.List;
import java.util.UUID;

public interface OrderService {

    OrderResponse createOrder(OrderRequest request, UUID userId);

    OrderResponse getOrderById(UUID orderId, UUID userId);

    List<OrderResponse> getOrdersByUser(UUID userId);

}
