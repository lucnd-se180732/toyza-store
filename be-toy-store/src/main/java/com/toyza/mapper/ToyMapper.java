package com.toyza.mapper;

import com.toyza.dto.response.ToyResponseDTO;
import com.toyza.entity.Toys;
import com.toyza.entity.ToyImage;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = {ToyImageMapper.class})
public interface ToyMapper {

    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "parentToyId", source = "parentToy.id")
    @Mapping(
        target = "childToys",
        qualifiedByName = "mapChildToys"
    )
    @Mapping(target = "toyImages", source = "toyImages")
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
    @Mapping(target = "toyImages", source = "toyImages")
    ToyResponseDTO toResponseWithoutChildren(Toys toy);
}