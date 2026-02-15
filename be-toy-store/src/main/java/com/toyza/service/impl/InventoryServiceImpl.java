package com.toyza.service.impl;

import com.toyza.dto.request.InventoryRequestDTO;
import com.toyza.dto.request.StockAdjustmentDTO;
import com.toyza.dto.request.StockTransferRequestDTO;
import com.toyza.dto.response.InventoryDetailResponseDTO;
import com.toyza.dto.response.InventoryResponseDTO;
import com.toyza.dto.response.StockReportDTO;
import com.toyza.entity.Branch;
import com.toyza.entity.Inventory;
import com.toyza.entity.Toys;
import com.toyza.enums.Status;
import com.toyza.exception.BusinessException;
import com.toyza.exception.ResourceNotFoundException;
import com.toyza.mapper.InventoryMapper;
import com.toyza.repository.BranchRepository;
import com.toyza.repository.InventoryRepository;
import com.toyza.repository.ToysRepository;
import com.toyza.service.interfaces.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final ToysRepository toysRepository;
    private final BranchRepository branchRepository;
    private final InventoryMapper inventoryMapper;

    @Override
    public InventoryResponseDTO createInventory(InventoryRequestDTO requestDTO) {
        // Check if inventory already exists for this toy and branch
        if (inventoryRepository.existsByToysIdAndBranchId(requestDTO.getToyId(), requestDTO.getBranchId())) {
            throw new BusinessException("Inventory already exists for this toy and branch");
        }

        Toys toy = toysRepository.findById(requestDTO.getToyId())
                .orElseThrow(() -> new ResourceNotFoundException("Toy not found with id: " + requestDTO.getToyId()));

        Branch branch = branchRepository.findById(requestDTO.getBranchId())
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id: " + requestDTO.getBranchId()));

        Inventory inventory = Inventory.builder()
                .toys(toy)
                .branch(branch)
                .quantity(requestDTO.getQuantity())
                .status(requestDTO.getStatus())
                .build();

        Inventory savedInventory = inventoryRepository.save(inventory);
        return inventoryMapper.toResponseDTO(savedInventory);
    }

    @Override
    public InventoryResponseDTO updateInventory(UUID id, InventoryRequestDTO requestDTO) {
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found with id: " + id));

        Toys toy = toysRepository.findById(requestDTO.getToyId())
                .orElseThrow(() -> new ResourceNotFoundException("Toy not found with id: " + requestDTO.getToyId()));

        Branch branch = branchRepository.findById(requestDTO.getBranchId())
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id: " + requestDTO.getBranchId()));

        inventory.setToys(toy);
        inventory.setBranch(branch);
        inventory.setQuantity(requestDTO.getQuantity());
        inventory.setStatus(requestDTO.getStatus());

        Inventory updatedInventory = inventoryRepository.save(inventory);
        return inventoryMapper.toResponseDTO(updatedInventory);
    }

    @Override
    @Transactional(readOnly = true)
    public InventoryDetailResponseDTO getInventoryById(UUID id) {
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found with id: " + id));
        return inventoryMapper.toDetailResponseDTO(inventory);
    }

    @Override
    @Transactional(readOnly = true)
    public InventoryDetailResponseDTO getInventoryByToyAndBranch(UUID toyId, UUID branchId) {
        Inventory inventory = inventoryRepository.findByToysIdAndBranchId(toyId, branchId)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found for toy: " + toyId + " and branch: " + branchId));
        return inventoryMapper.toDetailResponseDTO(inventory);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InventoryDetailResponseDTO> getAllInventoryByBranch(UUID branchId) {
        List<Inventory> inventories = inventoryRepository.findByBranchId(branchId);
        return inventoryMapper.toDetailResponseDTOList(inventories);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InventoryDetailResponseDTO> getAllInventoryByToy(UUID toyId) {
        List<Inventory> inventories = inventoryRepository.findByToysId(toyId);
        return inventoryMapper.toDetailResponseDTOList(inventories);
    }

    @Override
    public void deleteInventory(UUID id) {
        if (!inventoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Inventory not found with id: " + id);
        }
        inventoryRepository.deleteById(id);
    }

    @Override
    public InventoryResponseDTO importStock(UUID toyId, UUID branchId, Integer quantity) {
        if (quantity <= 0) {
            throw new BusinessException("Import quantity must be positive");
        }

        Inventory inventory = inventoryRepository.findByToysIdAndBranchId(toyId, branchId)
                .orElseGet(() -> {
                    Toys toy = toysRepository.findById(toyId)
                            .orElseThrow(() -> new ResourceNotFoundException("Toy not found"));
                    Branch branch = branchRepository.findById(branchId)
                            .orElseThrow(() -> new ResourceNotFoundException("Branch not found"));
                    return Inventory.builder()
                            .toys(toy)
                            .branch(branch)
                            .quantity(0)
                            .status(Status.ACTIVE)
                            .build();
                });

        inventory.setQuantity(inventory.getQuantity() + quantity);
        Inventory savedInventory = inventoryRepository.save(inventory);
        return inventoryMapper.toResponseDTO(savedInventory);
    }

    @Override
    public InventoryResponseDTO exportStock(UUID toyId, UUID branchId, Integer quantity) {
        if (quantity <= 0) {
            throw new BusinessException("Export quantity must be positive");
        }

        Inventory inventory = inventoryRepository.findByToysIdAndBranchId(toyId, branchId)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));

        if (inventory.getQuantity() < quantity) {
            throw new BusinessException("Insufficient stock. Available: " + inventory.getQuantity() + ", Required: " + quantity);
        }

        inventory.setQuantity(inventory.getQuantity() - quantity);
        Inventory savedInventory = inventoryRepository.save(inventory);
        return inventoryMapper.toResponseDTO(savedInventory);
    }

    @Override
    public InventoryResponseDTO adjustStock(StockAdjustmentDTO adjustmentDTO) {
        Inventory inventory = inventoryRepository.findByToysIdAndBranchId(
                        adjustmentDTO.getToyId(),
                        adjustmentDTO.getBranchId())
                .orElseGet(() -> {
                    Toys toy = toysRepository.findById(adjustmentDTO.getToyId())
                            .orElseThrow(() -> new ResourceNotFoundException("Toy not found"));
                    Branch branch = branchRepository.findById(adjustmentDTO.getBranchId())
                            .orElseThrow(() -> new ResourceNotFoundException("Branch not found"));
                    return Inventory.builder()
                            .toys(toy)
                            .branch(branch)
                            .quantity(0)
                            .status(Status.ACTIVE)
                            .build();
                });

        int newQuantity = inventory.getQuantity() + adjustmentDTO.getAdjustmentQuantity();
        if (newQuantity < 0) {
            throw new BusinessException("Adjustment would result in negative stock");
        }

        inventory.setQuantity(newQuantity);
        Inventory savedInventory = inventoryRepository.save(inventory);
        return inventoryMapper.toResponseDTO(savedInventory);
    }

    @Override
    public void transferStock(StockTransferRequestDTO transferRequestDTO) {
        if (transferRequestDTO.getFromBranchId().equals(transferRequestDTO.getToBranchId())) {
            throw new BusinessException("Cannot transfer to the same branch");
        }

        // Export from source branch
        exportStock(transferRequestDTO.getToyId(), transferRequestDTO.getFromBranchId(), transferRequestDTO.getQuantity());

        // Import to destination branch
        importStock(transferRequestDTO.getToyId(), transferRequestDTO.getToBranchId(), transferRequestDTO.getQuantity());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean checkStockAvailability(UUID toyId, UUID branchId, Integer requiredQuantity) {
        Integer availableStock = getAvailableStock(toyId, branchId);
        return availableStock >= requiredQuantity;
    }

    @Override
    @Transactional(readOnly = true)
    public Integer getAvailableStock(UUID toyId, UUID branchId) {
        return inventoryRepository.findByToysIdAndBranchId(toyId, branchId)
                .map(Inventory::getQuantity)
                .orElse(0);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<UUID, Integer> getStockDistributionByToy(UUID toyId) {
        List<Inventory> inventories = inventoryRepository.findAllByToyId(toyId);
        return inventories.stream()
                .collect(Collectors.toMap(
                        inv -> inv.getBranch().getId(),
                        Inventory::getQuantity
                ));
    }

    @Override
    @Transactional(readOnly = true)
    public List<InventoryDetailResponseDTO> getLowStockItems(UUID branchId, Integer threshold) {
        List<Inventory> inventories = inventoryRepository.findLowStockItems(branchId, threshold);
        return inventoryMapper.toDetailResponseDTOList(inventories);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InventoryDetailResponseDTO> getOutOfStockItems(UUID branchId) {
        List<Inventory> inventories = inventoryRepository.findOutOfStockItems(branchId);
        return inventoryMapper.toDetailResponseDTOList(inventories);
    }

    @Override
    @Transactional(readOnly = true)
    public StockReportDTO getStockReportByBranch(UUID branchId) {
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found"));

        List<Inventory> inventories = inventoryRepository.findByBranchId(branchId);
        List<InventoryDetailResponseDTO> details = inventoryMapper.toDetailResponseDTOList(inventories);

        int totalQuantity = inventories.stream()
                .mapToInt(Inventory::getQuantity)
                .sum();

        int lowStockCount = inventoryRepository.findLowStockItems(branchId, 10).size();
        int outOfStockCount = inventoryRepository.findOutOfStockItems(branchId).size();

        return StockReportDTO.builder()
                .branchId(branchId)
                .branchName(branch.getName())
                .totalItems(inventories.size())
                .totalQuantity(totalQuantity)
                .lowStockItemsCount(lowStockCount)
                .outOfStockItemsCount(outOfStockCount)
                .inventoryDetails(details)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public Integer getTotalStockAcrossAllBranches(UUID toyId) {
        return inventoryRepository.getTotalStockByToyId(toyId);
    }

    @Override
    public void reserveStockForOrder(UUID orderId, List<UUID> toyIds, List<Integer> quantities, UUID branchId) {
        // Implementation for reserving stock when order is created
        // This can be expanded to include a reservation table if needed
        for (int i = 0; i < toyIds.size(); i++) {
            UUID toyId = toyIds.get(i);
            Integer quantity = quantities.get(i);

            if (!checkStockAvailability(toyId, branchId, quantity)) {
                throw new BusinessException("Insufficient stock for toy: " + toyId);
            }
        }
    }

    @Override
    public void releaseStockForOrder(UUID orderId) {
        // Implementation for releasing reserved stock when order is cancelled
        // This can be expanded based on your reservation mechanism
    }

    @Override
    public void confirmStockOutForOrder(UUID orderId) {
        // Implementation for confirming stock out when order is shipped
        // This should actually reduce the inventory quantity
    }
}
