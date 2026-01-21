package com.toyza.service.interfaces;

import com.toyza.dto.response.WishlistResponseDTO;
import com.toyza.entity.WishList;

import java.util.UUID;

public interface WishlistService {

    WishlistResponseDTO getWishlistByUserId(UUID userId);

    WishlistResponseDTO addToWishlist(UUID userId, UUID toyId);

    WishlistResponseDTO removeFromWishlist(UUID userId, UUID toyId);

    void clearWishlist(UUID userId);

    void moveWishlistToCart(UUID userId);
}
