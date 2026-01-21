package com.toyza.repository;

import com.toyza.entity.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface PromotionRepository extends JpaRepository<Promotion, UUID> {

    @Query("""
        SELECT p FROM Promotion p
        WHERE p.enabled = true
        AND :now BETWEEN p.startDate AND p.endDate
        ORDER BY p.priority DESC
    """)
    List<Promotion> findActivePromotions(LocalDateTime now);
}
