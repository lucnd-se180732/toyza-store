package com.toyza.mapper;

import com.toyza.entity.Branch;

import java.util.List;

import org.mapstruct.Mapper;

import com.toyza.dto.response.BranchResponseDTO;

@Mapper(componentModel = "spring")
public interface BranchMapper {
	BranchResponseDTO toDto(Branch branch);

	List<BranchResponseDTO> toDtoList(List<Branch> branches);

	Branch toEntity(BranchResponseDTO dto);

	List<Branch> toEntityList(List<BranchResponseDTO> dtos);
}
