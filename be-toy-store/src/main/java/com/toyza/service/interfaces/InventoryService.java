package com.toyza.service.interfaces;

import com.toyza.dto.request.InventoryRequestDTO;
import com.toyza.dto.request.StockAdjustmentDTO;
import com.toyza.dto.request.StockTransferRequestDTO;
import com.toyza.dto.response.InventoryDetailResponseDTO;
import com.toyza.dto.response.InventoryResponseDTO;
import com.toyza.dto.response.StockReportDTO;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface InventoryService {

    // CRUD Operations
    InventoryResponseDTO createInventory(InventoryRequestDTO requestDTO);

    InventoryResponseDTO updateInventory(UUID id, InventoryRequestDTO requestDTO);

    InventoryDetailResponseDTO getInventoryById(UUID id);

    InventoryDetailResponseDTO getInventoryByToyAndBranch(UUID toyId, UUID branchId);

    List<InventoryDetailResponseDTO> getAllInventoryByBranch(UUID branchId);

    List<InventoryDetailResponseDTO> getAllInventoryByToy(UUID toyId);

    void deleteInventory(UUID id);

    // Stock Management
    InventoryResponseDTO importStock(UUID toyId, UUID branchId, Integer quantity);

    InventoryResponseDTO exportStock(UUID toyId, UUID branchId, Integer quantity);

    InventoryResponseDTO adjustStock(StockAdjustmentDTO adjustmentDTO);

    void transferStock(StockTransferRequestDTO transferRequestDTO);

    // Stock Checking
    boolean checkStockAvailability(UUID toyId, UUID branchId, Integer requiredQuantity);

    Integer getAvailableStock(UUID toyId, UUID branchId);

    Map<UUID, Integer> getStockDistributionByToy(UUID toyId);

    // Alerts & Reports
    List<InventoryDetailResponseDTO> getLowStockItems(UUID branchId, Integer threshold);

    List<InventoryDetailResponseDTO> getOutOfStockItems(UUID branchId);

    StockReportDTO getStockReportByBranch(UUID branchId);

    Integer getTotalStockAcrossAllBranches(UUID toyId);

    // Order Integration
    void reserveStockForOrder(UUID orderId, List<UUID> toyIds, List<Integer> quantities, UUID branchId);

    void releaseStockForOrder(UUID orderId);

    void confirmStockOutForOrder(UUID orderId);
}
