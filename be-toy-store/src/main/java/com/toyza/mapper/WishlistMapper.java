package com.toyza.mapper;

import com.toyza.dto.response.ToyResponseDTO;
import com.toyza.dto.response.WishlistResponseDTO;
import com.toyza.entity.WishList;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {ToyMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface WishlistMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "toys", source = "toys")
    WishlistResponseDTO toResponse(WishList wishList);
}