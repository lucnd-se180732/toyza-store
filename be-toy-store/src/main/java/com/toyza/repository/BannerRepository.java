package com.toyza.repository;

import com.toyza.entity.Banner;
import com.toyza.enums.BannerPosition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface BannerRepository extends JpaRepository<Banner, UUID> {

    @Query("""
        SELECT b FROM Banner b
        WHERE b.active = true
          AND b.position = :position
          AND (b.startTime IS NULL OR b.startTime <= CURRENT_TIMESTAMP)
          AND (b.endTime IS NULL OR b.endTime >= CURRENT_TIMESTAMP)
        ORDER BY b.priority ASC
    """)
    List<Banner> findActiveBannersByPosition(@Param("position") BannerPosition position);
}
