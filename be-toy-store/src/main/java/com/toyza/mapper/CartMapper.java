package com.toyza.mapper;

import com.toyza.dto.request.AddToCartRequestDTO;
import com.toyza.dto.response.CartResponseDTO;
import com.toyza.entity.Cart;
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

@Mapper(componentModel = "spring", uses = {OrderItemMapper.class})
public interface CartMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "orderItem", target = "orderItem")
    CartResponseDTO toResponse(Cart cart);

    default Page<CartResponseDTO> toResponsePage(Page<Cart> entitiesPage) {
        List<CartResponseDTO> responses = entitiesPage.getContent()
                .stream()
                .map(this::toResponse)
                .toList();
        return new PageImpl<>(responses, entitiesPage.getPageable(), entitiesPage.getTotalElements());
    }
}

