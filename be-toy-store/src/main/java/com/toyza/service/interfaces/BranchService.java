package com.toyza.service.interfaces;

import com.toyza.dto.request.BranchRequestDTO;
import com.toyza.dto.response.BranchResponseDTO;
import com.toyza.enums.Status;

import java.util.List;
import java.util.UUID;

public interface BranchService {

    BranchResponseDTO createBranch(BranchRequestDTO requestDTO);

    List<BranchResponseDTO> getAllBranches();

    BranchResponseDTO getBranchById(UUID id);

    BranchResponseDTO updateBranch(UUID id, BranchRequestDTO requestDTO);

    void deleteBranch(UUID id);

    List<BranchResponseDTO> searchBranchesByName(String name);

    List<BranchResponseDTO> getBranchesByStatus(Status status);

    boolean existsById(UUID id);

}
