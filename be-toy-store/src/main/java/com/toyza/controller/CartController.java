package com.toyza.controller;

import com.toyza.dto.request.AddToCartRequestDTO;
import com.toyza.dto.response.CartResponseDTO;
import com.toyza.enums.CartStatus;
import com.toyza.service.interfaces.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/carts")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<CartResponseDTO> getOrCreateCart(@PathVariable UUID userId) {
        CartResponseDTO cart = cartService.getOrCreateCart(userId);
        return ResponseEntity.ok(cart);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CartResponseDTO> getCartById(@PathVariable UUID id) {
        CartResponseDTO cart = cartService.getCartById(id);
        return ResponseEntity.ok(cart);
    }

    @PostMapping("/user/{userId}/items")
    public ResponseEntity<CartResponseDTO> addToCart(
            @PathVariable UUID userId,
            @Valid @RequestBody AddToCartRequestDTO request) {
        CartResponseDTO cart = cartService.addToCart(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(cart);

    }

    @DeleteMapping("/user/{userId}/items/{orderItemId}")
    public ResponseEntity<CartResponseDTO> removeFromCart(
            @PathVariable UUID userId,
            @PathVariable UUID orderItemId) {
        CartResponseDTO cart = cartService.removeFromCart(userId, orderItemId);
        return ResponseEntity.ok(cart);
    }

    @PatchMapping("/user/{userId}/items/{orderItemId}/quantity")
    public ResponseEntity<CartResponseDTO> updateCartItemQuantity(
            @PathVariable UUID userId,
            @PathVariable UUID orderItemId,
            @RequestParam Integer quantity) {
        CartResponseDTO cart = cartService.updateCartItemQuantity(userId, orderItemId, quantity);
        return ResponseEntity.ok(cart);
    }

    @PatchMapping("/user/{userId}/status")
    public ResponseEntity<CartResponseDTO> updateCartStatus(
            @PathVariable UUID userId,
            @RequestParam CartStatus status) {
        CartResponseDTO cart = cartService.updateCartStatus(userId, status);
        return ResponseEntity.ok(cart);
    }
    @PatchMapping("/{userId}/items/{orderItemId}/dec")
    public ResponseEntity<CartResponseDTO> decrease(
            @PathVariable UUID userId,
            @PathVariable UUID orderItemId) {

        return ResponseEntity.ok(
                cartService.decreaseCartItem(userId, orderItemId)
        );
    }

}