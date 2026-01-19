package com.toyza.service.impl;

import com.toyza.dto.request.AddToCartRequestDTO;
import com.toyza.dto.response.CartResponseDTO;
import com.toyza.entity.*;
import com.toyza.enums.CartStatus;
import com.toyza.exception.ResourceNotFoundException;
import com.toyza.mapper.CartMapper;
import com.toyza.repository.*;
import com.toyza.service.interfaces.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;
    private final ToysRepository toysRepository;
    private final CartMapper cartMapper;

    /* ===================== CORE ===================== */

    @Override
    @Transactional
    public CartResponseDTO getOrCreateCart(UUID userId) {
        Cart cart = getOrCreateCartEntity(userId);
        return cartMapper.toResponse(cart);
    }

    @Override
    @Transactional(readOnly = true)
    public CartResponseDTO getCartById(UUID id) {
        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found with id: " + id));
        return cartMapper.toResponse(cart);
    }

    /* ===================== ADD TO CART ===================== */

    @Override
    @Transactional
    public CartResponseDTO addToCart(UUID userId, AddToCartRequestDTO request) {

        Cart cart = getOrCreateCartEntity(userId);

        Toys toy = toysRepository.findById(request.getToyId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Toy not found with id: " + request.getToyId()));

        //  Tìm CartItem đã tồn tại
        CartItem existingItem = cart.getItems().stream()
                .filter(item -> item.getToyId().equals(request.getToyId()))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(
                    existingItem.getQuantity() + request.getQuantity()
            );
        } else {
            CartItem cartItem = CartItem.builder()
                    .cart(cart)
                    .toyId(toy.getId())
                    .quantity(request.getQuantity())
                    .build();

            cart.getItems().add(cartItem);
        }

        cartRepository.save(cart);
        return cartMapper.toResponse(cart);
    }

    /* ===================== REMOVE ===================== */

    @Override
    @Transactional
    public CartResponseDTO removeFromCart(UUID userId, UUID cartItemId) {

        Cart cart = getOrCreateCartEntity(userId);

        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "CartItem not found with id: " + cartItemId));

        // Check ownership
        if (!cartItem.getCart().getId().equals(cart.getId())) {
            throw new IllegalStateException("CartItem does not belong to this cart");
        }

        // Remove (orphanRemoval = true → auto delete)
        cart.getItems().remove(cartItem);

        cartRepository.save(cart);
        return cartMapper.toResponse(cart);
    }

    /* ===================== UPDATE QUANTITY ===================== */

    @Override
    @Transactional
    public CartResponseDTO updateCartItemQuantity(UUID userId, UUID cartItemId, Integer quantity) {

        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        Cart cart = getOrCreateCartEntity(userId);


        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "CartItem not found with id: " + cartItemId
                        ));
        // Check ownership
        if (!cartItem.getCart().getId().equals(cart.getId())) {
            throw new IllegalStateException("CartItem does not belong to this cart");
        }

        cartItem.setQuantity(quantity);

        cartRepository.save(cart);
        return cartMapper.toResponse(cart);
    }

    /* ===================== STATUS ===================== */

    @Override
    @Transactional
    public CartResponseDTO updateCartStatus(UUID userId, CartStatus status) {

        Cart cart = getOrCreateCartEntity(userId);
        if (cart.getStatus() == CartStatus.CHECKOUT) {
            throw new IllegalStateException("Cannot change status of checked out cart");
        }
        cart.setStatus(status);

//        cartRepository.save(cart);
        return cartMapper.toResponse(cart);
    }

    /* ===================== INTERNAL ===================== */

    private Cart getOrCreateCartEntity(UUID userId) {

        return cartRepository.findByUserId(userId)
                .orElseGet(() -> {

                    User user = userRepository.findById(userId)
                            .orElseThrow(() ->
                                    new ResourceNotFoundException(
                                            "User not found with id: " + userId));

                    Cart cart = Cart.builder()
                            .id(user.getId())
                            .user(user)
                            .status(CartStatus.ACTIVE)
                            .items(new HashSet<>())
                            .build();

                    return cartRepository.save(cart);
                });
    }

    @Override
    @Transactional
    public CartResponseDTO decreaseCartItem(UUID userId, UUID cartItemId) {

        Cart cart = getOrCreateCartEntity(userId);

        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "CartItem not found: " + cartItemId
                        ));

        //  Ownership check
        if (!cartItem.getCart().getId().equals(cart.getId())) {
            throw new IllegalStateException("CartItem does not belong to this cart");
        }

        // Decrease quantity OR remove
        if (cartItem.getQuantity() > 1) {
            cartItem.setQuantity(cartItem.getQuantity() - 1);
        } else {
            cart.getItems().remove(cartItem); // orphanRemoval = true
        }

        cartRepository.save(cart);
        return cartMapper.toResponse(cart);
    }

}
