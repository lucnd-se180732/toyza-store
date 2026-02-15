package com.toyza.service.impl;

import com.toyza.dto.request.BranchRequestDTO;
import com.toyza.dto.response.BranchResponseDTO;
import com.toyza.entity.Branch;
import com.toyza.enums.Status;
import com.toyza.exception.ResourceNotFoundException;
import com.toyza.mapper.BranchMapper;
import com.toyza.repository.BranchRepository;
import com.toyza.service.interfaces.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;
    private final BranchMapper branchMapper;

    @Override
    public BranchResponseDTO createBranch(BranchRequestDTO requestDTO) {
        Branch branch = branchMapper.toEntity(requestDTO);
        Branch savedBranch = branchRepository.save(branch);
        return branchMapper.toResponseDTO(savedBranch);
    }

    @Override
    public BranchResponseDTO updateBranch(UUID id, BranchRequestDTO requestDTO) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id: " + id));

        branchMapper.updateEntityFromDTO(requestDTO, branch);
        Branch updatedBranch = branchRepository.save(branch);
        return branchMapper.toResponseDTO(updatedBranch);
    }

    @Override
    @Transactional(readOnly = true)
    public BranchResponseDTO getBranchById(UUID id) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id: " + id));
        return branchMapper.toResponseDTO(branch);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BranchResponseDTO> getAllBranches(Pageable pageable) {
        Page<Branch> branches = branchRepository.findAll(pageable);
        return branches.map(branchMapper::toResponseDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BranchResponseDTO> getAllActiveBranches() {
        List<Branch> branches = branchRepository.findAll().stream()
                .filter(branch -> branch.getStatus() == Status.ACTIVE)
                .collect(Collectors.toList());
        return branchMapper.toResponseDTOList(branches);
    }

    @Override
    public void deleteBranch(UUID id) {
        if (!branchRepository.existsById(id)) {
            throw new ResourceNotFoundException("Branch not found with id: " + id);
        }
        branchRepository.deleteById(id);
    }

    @Override
    public void activateBranch(UUID id) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id: " + id));
        branch.setStatus(Status.ACTIVE);
        branchRepository.save(branch);
    }

    @Override
    public void deactivateBranch(UUID id) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id: " + id));
        branch.setStatus(Status.INACTIVE);
        branchRepository.save(branch);
    }
}
