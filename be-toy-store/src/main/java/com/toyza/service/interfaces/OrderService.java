package com.toyza.service.interfaces;

import com.toyza.dto.request.BuyNowRequest;
import com.toyza.dto.request.OrderRequest;
import com.toyza.dto.response.OrderResponse;

import java.util.List;
import java.util.UUID;

public interface OrderService {

    OrderResponse createOrder(OrderRequest request, UUID userId);

    OrderResponse getOrderById(UUID orderId, UUID userId);

    List<OrderResponse> getOrdersByUser(UUID userId);

    OrderResponse createOrderFromSelectedItems(OrderRequest request, UUID userId);

    OrderResponse buyNow(UUID userId, BuyNowRequest request);

    void onPaymentFailed(UUID orderId);

    void onPaymentSuccess(UUID orderId);

}
