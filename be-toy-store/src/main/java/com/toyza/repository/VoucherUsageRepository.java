package com.toyza.repository;

import com.toyza.entity.VoucherUsage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface VoucherUsageRepository extends JpaRepository<VoucherUsage, UUID> {

    long countByVoucherId(UUID voucherId);

    long countByVoucherIdAndUserId(UUID voucherId, UUID userId);

    Optional<VoucherUsage> findByOrderId(UUID orderId);

    boolean existsByVoucher_Id(UUID voucherId);
}
