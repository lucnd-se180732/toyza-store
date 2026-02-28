package com.toyza.controller;

import com.toyza.dto.request.InventoryRequestDTO;
import com.toyza.dto.request.StockAdjustmentDTO;
import com.toyza.dto.request.StockTransferRequestDTO;
import com.toyza.dto.response.InventoryDetailResponseDTO;
import com.toyza.dto.response.InventoryResponseDTO;
import com.toyza.dto.response.StockReportDTO;
import com.toyza.service.interfaces.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    // ========== CRUD Operations ==========

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<InventoryResponseDTO> createInventory(@Valid @RequestBody InventoryRequestDTO requestDTO) {
        InventoryResponseDTO response = inventoryService.createInventory(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<InventoryResponseDTO> updateInventory(
            @PathVariable UUID id,
            @Valid @RequestBody InventoryRequestDTO requestDTO) {
        InventoryResponseDTO response = inventoryService.updateInventory(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<InventoryDetailResponseDTO> getInventoryById(@PathVariable UUID id) {
        InventoryDetailResponseDTO response = inventoryService.getInventoryById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/toy/{toyId}/branch/{branchId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<InventoryDetailResponseDTO> getInventoryByToyAndBranch(
            @PathVariable UUID toyId,
            @PathVariable UUID branchId) {
        InventoryDetailResponseDTO response = inventoryService.getInventoryByToyAndBranch(toyId, branchId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/branch/{branchId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<List<InventoryDetailResponseDTO>> getAllInventoryByBranch(@PathVariable UUID branchId) {
        List<InventoryDetailResponseDTO> response = inventoryService.getAllInventoryByBranch(branchId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/toy/{toyId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<List<InventoryDetailResponseDTO>> getAllInventoryByToy(@PathVariable UUID toyId) {
        List<InventoryDetailResponseDTO> response = inventoryService.getAllInventoryByToy(toyId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteInventory(@PathVariable UUID id) {
        inventoryService.deleteInventory(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Stock Management ==========

    @PostMapping("/stock-imports")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<InventoryResponseDTO> importStock(
            @RequestParam UUID toyId,
            @RequestParam UUID branchId,
            @RequestParam Integer quantity) {
        InventoryResponseDTO response = inventoryService.importStock(toyId, branchId, quantity);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/stock-exports")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<InventoryResponseDTO> exportStock(
            @RequestParam UUID toyId,
            @RequestParam UUID branchId,
            @RequestParam Integer quantity) {
        InventoryResponseDTO response = inventoryService.exportStock(toyId, branchId, quantity);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/adjustments")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<InventoryResponseDTO> adjustStock(@Valid @RequestBody StockAdjustmentDTO adjustmentDTO) {
        InventoryResponseDTO response = inventoryService.adjustStock(adjustmentDTO);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/transfers")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> transferStock(@Valid @RequestBody StockTransferRequestDTO transferRequestDTO) {
        inventoryService.transferStock(transferRequestDTO);
        return ResponseEntity.ok().build();
    }

    // ========== Stock Checking ==========

    @GetMapping("/availability")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<Boolean> checkStockAvailability(
            @RequestParam UUID toyId,
            @RequestParam UUID branchId,
            @RequestParam Integer quantity) {
        boolean available = inventoryService.checkStockAvailability(toyId, branchId, quantity);
        return ResponseEntity.ok(available);
    }

    @GetMapping("/available-stock")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<Integer> getAvailableStock(
            @RequestParam UUID toyId,
            @RequestParam UUID branchId) {
        Integer stock = inventoryService.getAvailableStock(toyId, branchId);
        return ResponseEntity.ok(stock);
    }

    @GetMapping("/distribution/{toyId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<Map<UUID, Integer>> getStockDistribution(@PathVariable UUID toyId) {
        Map<UUID, Integer> distribution = inventoryService.getStockDistributionByToy(toyId);
        return ResponseEntity.ok(distribution);
    }

    @GetMapping("/total-stock/{toyId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<Integer> getTotalStockAcrossAllBranches(@PathVariable UUID toyId) {
        Integer totalStock = inventoryService.getTotalStockAcrossAllBranches(toyId);
        return ResponseEntity.ok(totalStock);
    }

    // ========== Alerts & Reports ==========

    @GetMapping("/branch/{branchId}/low-stock")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<InventoryDetailResponseDTO>> getLowStockItems(
            @PathVariable UUID branchId,
            @RequestParam(defaultValue = "10") Integer threshold) {
        List<InventoryDetailResponseDTO> response = inventoryService.getLowStockItems(branchId, threshold);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/branch/{branchId}/out-of-stock")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<InventoryDetailResponseDTO>> getOutOfStockItems(@PathVariable UUID branchId) {
        List<InventoryDetailResponseDTO> response = inventoryService.getOutOfStockItems(branchId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/branch/{branchId}/report")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<StockReportDTO> getStockReport(@PathVariable UUID branchId) {
        StockReportDTO report = inventoryService.getStockReportByBranch(branchId);
        return ResponseEntity.ok(report);
    }
}
