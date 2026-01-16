package com.toyza.service.interfaces;

import com.toyza.dto.request.AddToCartRequestDTO;
import com.toyza.dto.response.CartResponseDTO;
import com.toyza.enums.CartStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface CartService {

    CartResponseDTO getOrCreateCart(UUID userId);

    CartResponseDTO getCartById(UUID id);

    CartResponseDTO addToCart(UUID userId, AddToCartRequestDTO request);

    CartResponseDTO removeFromCart(UUID userId, UUID orderItemId);

    CartResponseDTO updateCartItemQuantity(UUID userId, UUID orderItemId, Integer quantity);

    CartResponseDTO updateCartStatus(UUID userId, CartStatus status);

    CartResponseDTO decreaseCartItem(UUID userId, UUID orderItemId);

}