package com.toyza.mapper;

import com.toyza.dto.response.ToyResponseDTO;
import com.toyza.entity.Toys;

import java.util.Set;
import java.util.stream.Collectors;

import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ToyMapper {

    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "parentToyId", source = "parentToy.id")
    @Mapping(
        target = "childToys",
        qualifiedByName = "mapChildToys"
    )
    ToyResponseDTO toResponse(Toys toy);

    @Named("mapChildToys")
    default Set<ToyResponseDTO> mapChildToys(Set<Toys> children) {
        if (children == null || children.isEmpty()) {
            return Set.of();
        }
        return children.stream()
                .map(this::toResponseWithoutChildren)
                .collect(Collectors.toSet());
    }

    @Named("withoutChildren")
    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "parentToyId", source = "parentToy.id")
    @Mapping(target = "childToys", ignore = true)
    ToyResponseDTO toResponseWithoutChildren(Toys toy);
}