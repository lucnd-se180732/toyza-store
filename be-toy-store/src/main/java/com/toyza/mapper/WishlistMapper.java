package com.toyza.mapper;

import com.toyza.dto.response.WishlistResponseDTO;
import com.toyza.entity.WishList;
import org.mapstruct.*;

@Mapper(
    componentModel = "spring",
    uses = ToyMapper.class
)
public interface WishlistMapper {

    @Mapping(
        target = "toys",
        qualifiedByName = "withoutChildren"
    )
    WishlistResponseDTO toResponse(WishList wishlist);
}