package com.toyza.controller;

import com.toyza.dto.request.BranchRequestDTO;
import com.toyza.dto.response.BranchResponseDTO;
import com.toyza.enums.Status;
import com.toyza.service.interfaces.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/branches")
@RequiredArgsConstructor
public class BranchController {

    private final BranchService branchService;

    @PostMapping
    public ResponseEntity<BranchResponseDTO> createBranch(@RequestBody BranchRequestDTO requestDTO) {
        BranchResponseDTO response = branchService.createBranch(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<BranchResponseDTO>> getAllBranches() {
        List<BranchResponseDTO> branches = branchService.getAllBranches();
        return ResponseEntity.ok(branches);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BranchResponseDTO> getBranchById(@PathVariable UUID id) {
        BranchResponseDTO branch = branchService.getBranchById(id);
        return ResponseEntity.ok(branch);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BranchResponseDTO> updateBranch(@PathVariable UUID id, @RequestBody BranchRequestDTO requestDTO) {
        BranchResponseDTO response = branchService.updateBranch(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBranch(@PathVariable UUID id) {
        branchService.deleteBranch(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<BranchResponseDTO>> searchBranchesByName(@RequestParam String name) {
        List<BranchResponseDTO> branches = branchService.searchBranchesByName(name);
        return ResponseEntity.ok(branches);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<BranchResponseDTO>> getBranchesByStatus(@PathVariable Status status) {
        List<BranchResponseDTO> branches = branchService.getBranchesByStatus(status);
        return ResponseEntity.ok(branches);
    }

    @GetMapping("/{id}/exists")
    public ResponseEntity<Boolean> existsById(@PathVariable UUID id) {
        boolean exists = branchService.existsById(id);
        return ResponseEntity.ok(exists);
    }
}
