package com.toyza.mapper;

import com.toyza.dto.response.CartItemResponseDTO;
import com.toyza.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "toyId", source = "toyId")
    @Mapping(target = "toyName", source = "toyName")
    CartItemResponseDTO toOrderItemResponseDTO(OrderItem orderItem);

    List<CartItemResponseDTO> toOrderItemResponseDTOList(List<OrderItem> orderItems);

    Set<CartItemResponseDTO> toOrderItemResponseDTOSet(Set<OrderItem> orderItems);
}
