package com.toyza.controller;

import com.toyza.dto.response.WishlistResponseDTO;
import com.toyza.service.interfaces.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/wishlists")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService wishlistService;

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAuthority('CUSTOMER_READ')")
    public ResponseEntity<WishlistResponseDTO> getWishlist(@PathVariable UUID userId) {
        WishlistResponseDTO response = wishlistService.getWishlistByUserId(userId);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/user/{userId}/toys/{toyId}")
    @PreAuthorize("hasAuthority('CUSTOMER_UPDATE')")
    public ResponseEntity<WishlistResponseDTO> addToWishlist(
            @PathVariable UUID userId,
            @PathVariable UUID toyId) {
        WishlistResponseDTO response = wishlistService.addToWishlist(userId, toyId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/user/{userId}/toys/{toyId}")
    @PreAuthorize("hasAuthority('CUSTOMER_UPDATE')")
    public ResponseEntity<WishlistResponseDTO> removeFromWishlist(
            @PathVariable UUID userId,
            @PathVariable UUID toyId) {
        WishlistResponseDTO response = wishlistService.removeFromWishlist(userId, toyId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/user/{userId}")
    @PreAuthorize("hasAuthority('CUSTOMER_DELETE')")
    public ResponseEntity<Void> clearWishlist(@PathVariable UUID userId) {
        wishlistService.clearWishlist(userId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/user/{userId}/move-to-cart")
    @PreAuthorize("hasAuthority('CUSTOMER_UPDATE')")
    public ResponseEntity<Void> moveWishlistToCart(@PathVariable UUID userId) {
        wishlistService.moveWishlistToCart(userId);
        return ResponseEntity.ok().build();
    }
}