package com.toyza.mapper;

import com.toyza.dto.request.AddToCartRequestDTO;
import com.toyza.dto.response.CartItemResponseDTO;
import com.toyza.dto.response.CartResponseDTO;
import com.toyza.entity.Cart;
import com.toyza.entity.CartItem;
import com.toyza.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface CartMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "items", target = "items")
    CartResponseDTO toResponse(Cart cart);

    @Mapping(source = "toy.id", target = "toyId")
    @Mapping(source = "toy.name", target = "toyName")
    CartItemResponseDTO toItemResponse(CartItem item);

    @Named("mapOrderItemsToIds")
    default Set<UUID> mapOrderItemsToIds(Set<OrderItem> orderItems) {
        if (orderItems == null || orderItems.isEmpty()) {
            return Set.of();
        }
        return orderItems.stream()
                .filter(item -> item != null && item.getId() != null)
                .map(OrderItem::getId)
                .collect(Collectors.toSet());
    }

    default Page<CartResponseDTO> toResponsePage(Page<Cart> entitiesPage) {
        List<CartResponseDTO> responses = entitiesPage.getContent()
                .stream()
                .map(this::toResponse)
                .toList();
        return new PageImpl<>(responses, entitiesPage.getPageable(), entitiesPage.getTotalElements());
    }
}

