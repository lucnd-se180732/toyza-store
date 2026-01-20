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
@RequestMapping("/carts")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/me")
    public ResponseEntity<CartResponseDTO> getOrCreateCart(
            @RequestParam UUID userId
    ) {
        return ResponseEntity.ok(cartService.getOrCreateCart(userId));
    }

    @GetMapping("/{cartId}")
    public ResponseEntity<CartResponseDTO> getCartById(@PathVariable UUID cartId) {
        return ResponseEntity.ok(cartService.getCartById(cartId));
    }

    @PostMapping("/me/items")
    public ResponseEntity<CartResponseDTO> addItem(
            @RequestParam UUID userId,
            @Valid @RequestBody AddToCartRequestDTO request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cartService.addToCart(userId, request));
    }

    @DeleteMapping("/me/items/{cartItemId}")
    public ResponseEntity<CartResponseDTO> removeItem(
            @RequestParam UUID userId,
            @PathVariable UUID cartItemId
    ) {
        return ResponseEntity.ok(
                cartService.removeFromCart(userId, cartItemId)
        );
    }

    @PatchMapping("/me/items/{cartItemId}/quantity")
    public ResponseEntity<CartResponseDTO> updateQuantity(
            @RequestParam UUID userId,
            @PathVariable UUID cartItemId,
            @RequestParam Integer quantity
    ) {
        return ResponseEntity.ok(
                cartService.updateCartItemQuantity(userId, cartItemId, quantity)
        );
    }

    @PatchMapping("/me/items/{cartItemId}/decrease")
    public ResponseEntity<CartResponseDTO> decreaseQuantity(
            @RequestParam UUID userId,
            @PathVariable UUID cartItemId
    ) {
        return ResponseEntity.ok(
                cartService.decreaseCartItem(userId, cartItemId)
        );
    }

    @PatchMapping("/me/status")
    public ResponseEntity<CartResponseDTO> updateStatus(
            @RequestParam UUID userId,
            @RequestParam CartStatus status
    ) {
        return ResponseEntity.ok(
                cartService.updateCartStatus(userId, status)
        );
    }

}