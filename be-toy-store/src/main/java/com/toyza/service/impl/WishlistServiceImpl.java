package com.toyza.service.impl;

import com.toyza.dto.request.AddToCartRequestDTO;
import com.toyza.dto.response.WishlistResponseDTO;
import com.toyza.entity.Toys;
import com.toyza.entity.User;
import com.toyza.entity.WishList;
import com.toyza.exception.ResourceNotFoundException;
import com.toyza.mapper.WishlistMapper;
import com.toyza.repository.ToysRepository;
import com.toyza.repository.UserRepository;
import com.toyza.repository.WishlistRepository;
import com.toyza.service.interfaces.CartService;
import com.toyza.service.interfaces.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl implements WishlistService {

    private final WishlistRepository wishlistRepository;
    private final UserRepository userRepository;
    private final ToysRepository toysRepository;
    private final WishlistMapper wishlistMapper;
    private final CartService cartService;

    @Override
    @Transactional(readOnly = true)
    public WishlistResponseDTO getWishlistByUserId(UUID userId) {
        WishList wishlist = wishlistRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Wishlist not found for user: " + userId));

        return wishlistMapper.toResponse(wishlist);
    }

    @Override
    @Transactional
    public WishlistResponseDTO addToWishlist(UUID userId, UUID toyId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        WishList wishlist = wishlistRepository.findByUserId(userId)
                .orElseGet(() -> {
                    WishList newWishlist = WishList.builder()
                            .id(userId)
                            .user(user)
                            .toys(new HashSet<>())
                            .build();
                    return wishlistRepository.save(newWishlist);
                });

        Toys toy = toysRepository.findById(toyId)
                .orElseThrow(() -> new ResourceNotFoundException("Toy not found with id: " + toyId));

        wishlist.getToys().add(toy);
        wishlistRepository.save(wishlist);

        return wishlistMapper.toResponse(wishlist);
    }

    @Override
    @Transactional
    public WishlistResponseDTO removeFromWishlist(UUID userId, UUID toyId) {

        WishList wishlist = wishlistRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Wishlist not found for user: " + userId));

        boolean removed = wishlist.getToys().removeIf(toy -> toy.getId().equals(toyId));

        if (!removed) {
            throw new ResourceNotFoundException("Toy not found in wishlist with id: " + toyId);
        }

        wishlistRepository.save(wishlist);
        return wishlistMapper.toResponse(wishlist);
    }

    @Override
    @Transactional
    public void clearWishlist(UUID userId) {

        WishList wishlist = wishlistRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Wishlist not found for user: " + userId));

        wishlist.getToys().clear();
        wishlistRepository.save(wishlist);
    }

    @Override
    @Transactional
    public void moveWishlistToCart(UUID userId) {

        WishList wishlist = wishlistRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Wishlist not found for user: " + userId));

        for (Toys toy : wishlist.getToys()) {
            cartService.addToCart(userId, new AddToCartRequestDTO(toy.getId(), 1));
        }

        wishlist.getToys().clear();
        wishlistRepository.save(wishlist);
    }
}