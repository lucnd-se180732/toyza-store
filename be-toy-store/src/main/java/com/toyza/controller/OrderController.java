package com.toyza.controller;

import com.toyza.dto.request.BuyNowRequest;
import com.toyza.dto.request.OrderRequest;
import com.toyza.dto.response.OrderResponse;
import com.toyza.service.interfaces.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/checkout")
    public ResponseEntity<OrderResponse> checkout(
            @RequestBody @Valid OrderRequest request,
            @RequestHeader("X-USER-ID") UUID userId) {

        OrderResponse response =
                orderService.createOrder(request, userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/checkout-selected")
    public ResponseEntity<OrderResponse> checkoutSelected(
            @RequestBody @Valid OrderRequest request,
            @RequestHeader("X-USER-ID") UUID userId) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderService.createOrderFromSelectedItems(request, userId));
    }


    @PostMapping("/buy-now")
    public ResponseEntity<OrderResponse> buyNow(
            @RequestBody @Valid BuyNowRequest request,
            @RequestHeader("X-USER-ID") UUID userId) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderService.buyNow(userId, request));
    }


    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrderById(
            @PathVariable UUID orderId,
            @RequestHeader("X-USER-ID") UUID userId) {

        return ResponseEntity.ok(
                orderService.getOrderById(orderId, userId)
        );
    }


    @GetMapping
    public ResponseEntity<?> getOrdersByUser(
            @RequestHeader("X-USER-ID") UUID userId) {

        return ResponseEntity.ok(
                orderService.getOrdersByUser(userId)
        );
    }

}
