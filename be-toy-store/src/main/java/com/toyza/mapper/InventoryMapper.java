package com.toyza.mapper;

import com.toyza.dto.response.InventoryDetailResponseDTO;
import com.toyza.dto.response.InventoryResponseDTO;
import com.toyza.entity.Inventory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface InventoryMapper {

    @Mapping(source = "toys.id", target = "toyId")
    @Mapping(source = "branch.id", target = "branchId")
    InventoryResponseDTO toResponseDTO(Inventory inventory);

    @Mapping(source = "toys.id", target = "toyId")
    @Mapping(source = "toys.name", target = "toyName")
    @Mapping(source = "toys.sku", target = "toySku")
    @Mapping(source = "toys.price", target = "toyPrice")
    @Mapping(source = "branch.id", target = "branchId")
    @Mapping(source = "branch.name", target = "branchName")
    @Mapping(source = "branch.address", target = "branchAddress")
    InventoryDetailResponseDTO toDetailResponseDTO(Inventory inventory);

    List<InventoryResponseDTO> toResponseDTOList(List<Inventory> inventories);

    List<InventoryDetailResponseDTO> toDetailResponseDTOList(List<Inventory> inventories);
}
