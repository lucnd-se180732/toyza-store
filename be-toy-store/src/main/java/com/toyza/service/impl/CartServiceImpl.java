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
    private final OrderItemRepository orderItemRepository;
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
                        new ResourceNotFoundException("Toy not found with id: " + request.getToyId()));

        // 🔒 Tìm item đã tồn tại trong CART
        OrderItem existingItem = cart.getOrderItem().stream()
                .filter(item -> item.getToys().getId().equals(toy.getId()))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            int newQty = existingItem.getQuantity() + request.getQuantity();
            existingItem.setQuantity(newQty);
            existingItem.setTotalPrice(
                    toy.getPrice().multiply(BigDecimal.valueOf(newQty))
            );
            orderItemRepository.save(existingItem);
        } else {
            OrderItem orderItem = OrderItem.builder()
                    .toys(toy)
                    .quantity(request.getQuantity())
                    .totalPrice(
                            toy.getPrice().multiply(BigDecimal.valueOf(request.getQuantity()))
                    )
                    .cart(cart)
                    .build();

            orderItemRepository.save(orderItem);
            cart.getOrderItem().add(orderItem);
        }

        cartRepository.save(cart);
        return cartMapper.toResponse(cart);
    }

    /* ===================== REMOVE ===================== */

    @Override
    @Transactional
    public CartResponseDTO removeFromCart(UUID userId, UUID orderItemId) {

        Cart cart = getOrCreateCartEntity(userId);

        OrderItem orderItem = orderItemRepository.findById(orderItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("OrderItem not found with id: " + orderItemId));

        boolean belongsToCart = cart.getOrderItem().stream()
                .anyMatch(item -> item.getOrderId().equals(orderItemId));

        if (!belongsToCart) {
            throw new IllegalStateException("OrderItem does not belong to this cart");
        }

        cart.getOrderItem().removeIf(item -> item.getOrderId().equals(orderItemId));
        orderItemRepository.delete(orderItem);

        cartRepository.save(cart);
        return cartMapper.toResponse(cart);
    }

    /* ===================== UPDATE QUANTITY ===================== */

    @Override
    @Transactional
    public CartResponseDTO updateCartItemQuantity(UUID userId, UUID orderItemId, Integer quantity) {

        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        Cart cart = getOrCreateCartEntity(userId);

        OrderItem orderItem = cart.getOrderItem().stream()
                .filter(item -> item.getOrderId().equals(orderItemId))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("OrderItem not found in cart"));

        orderItem.setQuantity(quantity);
        orderItem.setTotalPrice(
                orderItem.getToys().getPrice().multiply(BigDecimal.valueOf(quantity))
        );

        orderItemRepository.save(orderItem);
        return cartMapper.toResponse(cart);
    }

    /* ===================== STATUS ===================== */

    @Override
    @Transactional
    public CartResponseDTO updateCartStatus(UUID userId, CartStatus status) {

        Cart cart = getOrCreateCartEntity(userId);
        cart.setStatus(status);

        cartRepository.save(cart);
        return cartMapper.toResponse(cart);
    }

    /* ===================== INTERNAL ===================== */

    private Cart getOrCreateCartEntity(UUID userId) {

        return cartRepository.findByUserId(userId)
                .orElseGet(() -> {

                    User user = userRepository.findById(userId)
                            .orElseThrow(() ->
                                    new ResourceNotFoundException("User not found with id: " + userId));

                    Cart cart = Cart.builder()
                            .id(user.getId()) // shared PK (theo design của bạn)
                            .user(user)
                            .status(CartStatus.ACTIVE)
                            .orderItem(new HashSet<>())
                            .build();

                    return cartRepository.save(cart);
                });
    }

    @Override
    @Transactional
    public CartResponseDTO decreaseCartItem(UUID userId, UUID orderItemId) {

        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cart not found for user: " + userId));

        OrderItem item = orderItemRepository.findById(orderItemId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "OrderItem not found: " + orderItemId));

        if (!cart.getOrderItem().contains(item)) {
            throw new IllegalStateException("OrderItem does not belong to this cart");
        }

        if (item.getQuantity() > 1) {
            int newQty = item.getQuantity() - 1;
            item.setQuantity(newQty);
            item.setTotalPrice(
                    item.getToys().getPrice()
                            .multiply(BigDecimal.valueOf(newQty))
            );
            orderItemRepository.save(item);
        } else {
            cart.getOrderItem().remove(item);
            orderItemRepository.delete(item);
        }

        return cartMapper.toResponse(cart);
    }

}
