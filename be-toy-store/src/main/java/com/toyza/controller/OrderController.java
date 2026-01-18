package com.toyza.controller;

import com.toyza.dto.request.OrderRequest;
import com.toyza.dto.response.OrderResponse;
import com.toyza.service.interfacces.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/carts")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @RequestBody @Valid OrderRequest request,
            @RequestHeader("X-USER-ID") UUID userId) {

        OrderResponse response =
                orderService.createOrder(request,userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
