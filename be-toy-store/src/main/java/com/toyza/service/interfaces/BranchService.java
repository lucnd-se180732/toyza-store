package com.toyza.service.interfaces;

import com.toyza.dto.request.BranchRequestDTO;
import com.toyza.dto.response.BranchResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface BranchService {

    BranchResponseDTO createBranch(BranchRequestDTO requestDTO);

    BranchResponseDTO updateBranch(UUID id, BranchRequestDTO requestDTO);

    BranchResponseDTO getBranchById(UUID id);

    Page<BranchResponseDTO> getAllBranches(Pageable pageable);

    List<BranchResponseDTO> getAllActiveBranches();

    void deleteBranch(UUID id);

    void activateBranch(UUID id);

    void deactivateBranch(UUID id);
}
