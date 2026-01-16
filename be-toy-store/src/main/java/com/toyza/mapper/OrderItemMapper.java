package com.toyza.mapper;

import com.toyza.dto.response.OrderItemResponseDTO;
import com.toyza.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    @Mapping(target = "id", source = "orderId")
    @Mapping(target = "toyId", source = "toys.id")
    @Mapping(target = "toyName", source = "toys.name")
    OrderItemResponseDTO toOrderItemResponseDTO(OrderItem orderItem);

    List<OrderItemResponseDTO> toOrderItemResponseDTOList(List<OrderItem> orderItems);

    Set<OrderItemResponseDTO> toOrderItemResponseDTOSet(Set<OrderItem> orderItems);
}
