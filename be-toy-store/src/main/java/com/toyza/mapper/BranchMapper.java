package com.toyza.mapper;

import com.toyza.dto.request.BranchRequestDTO;
import com.toyza.dto.response.BranchResponseDTO;
import com.toyza.entity.Branch;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BranchMapper {

    BranchResponseDTO toResponseDTO(Branch branch);

    Branch toEntity(BranchRequestDTO requestDTO);

    List<BranchResponseDTO> toResponseDTOList(List<Branch> branches);

    void updateEntityFromDTO(BranchRequestDTO requestDTO, @MappingTarget Branch branch);
}
