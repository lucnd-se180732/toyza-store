package com.toyza.repository;

import com.toyza.entity.FeedBack;
import com.toyza.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface FeedBackRepository extends JpaRepository<FeedBack, UUID> {
    @Query("SELECT f FROM FeedBack f LEFT JOIN FETCH f.user WHERE f.toys.id = :toyId AND f.status = :status AND f.isApproved = :isApproved AND f.deletedAt IS NULL")
    List<FeedBack> findByToysIdAndStatusAndIsApprovedAndDeletedAtIsNullWithUser(@Param("toyId") UUID toyId, @Param("status") Status status, @Param("isApproved") Boolean isApproved);
    
    List<FeedBack> findByToysIdAndDeletedAtIsNull(UUID toyId);
    List<FeedBack> findByUserIdAndDeletedAtIsNull(UUID userId);
    
    @Query("SELECT f FROM FeedBack f LEFT JOIN FETCH f.user WHERE f.isApproved = :isApproved AND f.deletedAt IS NULL")
    List<FeedBack> findByIsApprovedAndDeletedAtIsNullWithUser(@Param("isApproved") Boolean isApproved);
    
    @Query("SELECT f FROM FeedBack f LEFT JOIN FETCH f.user WHERE f.deletedAt IS NULL")
    List<FeedBack> findAllByDeletedAtIsNullWithUser();
}
