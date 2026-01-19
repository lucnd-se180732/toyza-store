package com.toyza.mapper;

import com.toyza.dto.response.ToyResponseDTO;
import com.toyza.entity.Toys;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ToyMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "price", source = "price")
    @Mapping(target = "sku", source = "sku")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "categoryId", source = "category.id")
    ToyResponseDTO toResponse(Toys toy);
}