package com.toyza.mapper;

import com.toyza.dto.request.ToyImageRequestDTO;
import com.toyza.dto.response.ToyImageResponseDTO;
import com.toyza.entity.ToyImage;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ToyImageMapper {
    
    ToyImageResponseDTO toResponse(ToyImage toyImage);
    
    ToyImage toEntity(ToyImageRequestDTO toyImageRequestDTO);
}
