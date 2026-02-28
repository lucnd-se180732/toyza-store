package com.toyza.repository;

import com.toyza.entity.Inventory;
import com.toyza.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InventoryRepository extends JpaRepository<Inventory, UUID> {

    Optional<Inventory> findByToysIdAndBranchId(UUID toyId, UUID branchId);

    List<Inventory> findByBranchId(UUID branchId);

    List<Inventory> findByToysId(UUID toyId);

    List<Inventory> findByStatus(Status status);

    List<Inventory> findByBranchIdAndStatus(UUID branchId, Status status);

    @Query("SELECT i FROM Inventory i WHERE i.branch.id = :branchId AND i.quantity <= :threshold")
    List<Inventory> findLowStockItems(@Param("branchId") UUID branchId, @Param("threshold") Integer threshold);

    @Query("SELECT i FROM Inventory i WHERE i.branch.id = :branchId AND i.quantity = 0")
    List<Inventory> findOutOfStockItems(@Param("branchId") UUID branchId);

    @Query("SELECT i FROM Inventory i WHERE i.toys.id = :toyId")
    List<Inventory> findAllByToyId(@Param("toyId") UUID toyId);

    @Query("SELECT COALESCE(SUM(i.quantity), 0) FROM Inventory i WHERE i.toys.id = :toyId")
    Integer getTotalStockByToyId(@Param("toyId") UUID toyId);

    @Query("SELECT i FROM Inventory i WHERE i.quantity <= :threshold AND i.status = :status")
    List<Inventory> findLowStockItemsAcrossAllBranches(@Param("threshold") Integer threshold, @Param("status") Status status);

    boolean existsByToysIdAndBranchId(UUID toyId, UUID branchId);
}
