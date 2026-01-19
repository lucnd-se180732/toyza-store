package com.toyza.mapper;

import org.mapstruct.*;

import com.toyza.dto.response.CategoryResponseDTO;
import com.toyza.entity.Category;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    CategoryResponseDTO toResponse(Category category);
}
