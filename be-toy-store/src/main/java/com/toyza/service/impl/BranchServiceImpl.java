package com.toyza.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.toyza.dto.request.BranchRequestDTO;
import com.toyza.dto.response.BranchResponseDTO;
import com.toyza.entity.Branch;
import com.toyza.enums.Status;
import com.toyza.exception.ResourceNotFoundException;
import com.toyza.mapper.BranchMapper;
import com.toyza.repository.BranchRepository;
import com.toyza.service.interfaces.BranchService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;
    private final BranchMapper branchMapper;

    @Override
    @Transactional
    public BranchResponseDTO createBranch(BranchRequestDTO requestDTO) {
        Branch branch = Branch.builder()
                .name(requestDTO.getName())
                .address(requestDTO.getAddress())
                .status(Status.valueOf(requestDTO.getStatus()))
                .build();

        Branch savedBranch = branchRepository.save(branch);
        return branchMapper.toDto(savedBranch);
    }

    @Override
    public List<BranchResponseDTO> getAllBranches() {
        List<Branch> branches = branchRepository.findAll();
        return branchMapper.toDtoList(branches);
    }

    @Override
    public BranchResponseDTO getBranchById(UUID id) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id: " + id));
        return branchMapper.toDto(branch);
    }

    @Override
    @Transactional
    public BranchResponseDTO updateBranch(UUID id, BranchRequestDTO requestDTO) {
        Branch existingBranch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id: " + id));

        existingBranch.setName(requestDTO.getName());
        existingBranch.setAddress(requestDTO.getAddress());
        existingBranch.setStatus(Status.valueOf(requestDTO.getStatus()));

        Branch updatedBranch = branchRepository.save(existingBranch);
        return branchMapper.toDto(updatedBranch);
    }

    @Override
    @Transactional
    public void deleteBranch(UUID id) {
        if (!branchRepository.existsById(id)) {
            throw new ResourceNotFoundException("Branch not found with id: " + id);
        }
        branchRepository.deleteById(id);
    }

    @Override
    public List<BranchResponseDTO> searchBranchesByName(String name) {
        List<Branch> branches = branchRepository.findAll().stream()
                .filter(branch -> branch.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
        return branchMapper.toDtoList(branches);
    }

    @Override
    public List<BranchResponseDTO> getBranchesByStatus(Status status) {
        List<Branch> branches = branchRepository.findAll().stream()
                .filter(branch -> branch.getStatus().equals(status))
                .collect(Collectors.toList());
        return branchMapper.toDtoList(branches);
    }

    @Override
    public boolean existsById(UUID id) {
        return branchRepository.existsById(id);
    }

}
