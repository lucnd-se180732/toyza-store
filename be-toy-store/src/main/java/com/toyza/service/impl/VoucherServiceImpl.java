package com.toyza.service.impl;

import com.toyza.dto.request.CreateVoucherRequest;
import com.toyza.dto.request.UpdateVoucherRequest;
import com.toyza.dto.response.VoucherResponse;
import com.toyza.mapper.VoucherMapper;
import com.toyza.service.result.VoucherValidationResult;
import com.toyza.entity.Voucher;
import com.toyza.entity.VoucherUsage;
import com.toyza.enums.Status;
import com.toyza.exception.BusinessException;
import com.toyza.repository.VoucherRepository;
import com.toyza.repository.VoucherUsageRepository;
import com.toyza.service.interfaces.VoucherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VoucherServiceImpl implements VoucherService {

    private final VoucherRepository voucherRepository;
    private final VoucherUsageRepository voucherUsageRepository;
    private final VoucherMapper voucherMapper;

    @Override
    public VoucherResponse create(CreateVoucherRequest request) {
        if (voucherRepository.existsByCode(request.getCode())) {
            throw new BusinessException("Voucher code already exists");
        }

        Voucher voucher = voucherMapper.toEntity(request);
        return voucherMapper.toResponse(voucherRepository.save(voucher));
    }

    @Override
    public VoucherResponse update(UUID id, UpdateVoucherRequest request) {
        Voucher voucher = voucherRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Voucher not found"));

        boolean hasUsage =
                voucher.getUsedCount() > 0 ||
                        voucherUsageRepository.existsByVoucher_Id(id);

        if (hasUsage && request.getStatus() == null
                && request.getEndDate() == null
                && request.getName() == null
                && request.getDescription() == null) {
            throw new BusinessException("Nothing allowed to update");
        }

        voucherMapper.updateEntity(request, voucher);

        return voucherMapper.toResponse(voucherRepository.save(voucher));
    }

    @Override
    @Transactional(readOnly = true)
    public VoucherResponse getById(UUID id) {
        return voucherMapper.toResponse(
                voucherRepository.findById(id)
                        .orElseThrow(() -> new BusinessException("Voucher not found"))
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<VoucherResponse> getAll() {
        return voucherRepository.findAll()
                .stream()
                .map(voucherMapper::toResponse)
                .toList();
    }

    @Override
    public VoucherValidationResult validateVoucher(String code, UUID userId, BigDecimal orderTotal, int totalItemQuantity) {
        Voucher voucher = voucherRepository.findByCode(code)
                .orElseThrow(() -> new BusinessException("Voucher không tồn tại"));

        // 1. status
        if (voucher.getStatus() != Status.ACTIVE) {
            throw new BusinessException("Voucher không khả dụng");
        }

        // 2. thời gian
        LocalDateTime now = LocalDateTime.now();
        if ((voucher.getStartDate() != null && now.isBefore(voucher.getStartDate())) ||
                (voucher.getEndDate() != null && now.isAfter(voucher.getEndDate()))) {
            throw new BusinessException("Voucher đã hết hạn");
        }

        // 3. min order value
        if (voucher.getMinOrderValue() != null &&
                orderTotal.compareTo(voucher.getMinOrderValue()) < 0) {
            throw new BusinessException("Chưa đạt giá trị đơn tối thiểu");
        }

        // 4. min quantity
        if (voucher.getMinQuantityItem() != null &&
                totalItemQuantity < voucher.getMinQuantityItem()) {
            throw new BusinessException("Chưa đạt số lượng sản phẩm tối thiểu");
        }

        // 5. usage limit
        long used = voucherUsageRepository.countByVoucherId(voucher.getId());
        if (voucher.getUsageLimit() != null && used >= voucher.getUsageLimit()) {
            throw new BusinessException("Voucher đã hết lượt sử dụng");
        }

        // 6. usage per user
        long userUsed = voucherUsageRepository
                .countByVoucherIdAndUserId(voucher.getId(), userId);

        if (voucher.getUsagePerUser() != null &&
                userUsed >= voucher.getUsagePerUser()) {
            throw new BusinessException("Bạn đã dùng voucher này quá số lần cho phép");
        }

        // 7. calculate discount
        BigDecimal discount = calculateDiscount(voucher, orderTotal);
        BigDecimal finalAmount = orderTotal.subtract(discount);

        return new VoucherValidationResult(
                voucher,
                discount,
                finalAmount
        );
    }

    @Override
    public void applyVoucher(Voucher voucher, UUID userId, UUID orderId, BigDecimal orderTotal) {
        // 1. lock voucher
        Voucher lockedVoucher = voucherRepository
                .findByIdForUpdate(voucher.getId())
                .orElseThrow(() -> new BusinessException("Voucher không tồn tại"));

        // 2. re-check usage limit
        long used = voucherUsageRepository.countByVoucherId(lockedVoucher.getId());
        if (lockedVoucher.getUsageLimit() != null &&
                used >= lockedVoucher.getUsageLimit()) {
            throw new BusinessException("Voucher đã hết lượt");
        }

        // 3. save usage
        VoucherUsage usage = VoucherUsage.builder()
                .voucher(lockedVoucher)
                .userId(userId)
                .orderId(orderId)
                .usedAt(LocalDateTime.now())
                .build();

        voucherUsageRepository.save(usage);

        // 4. update cache counter
        lockedVoucher.setUsedCount(lockedVoucher.getUsedCount() + 1);
    }

    @Override
    public void rollbackVoucher(UUID orderId) {
        VoucherUsage usage = voucherUsageRepository
                .findByOrderId(orderId)
                .orElse(null);

        if (usage == null) {
            return;
        }

        Voucher voucher = usage.getVoucher();
        voucherUsageRepository.delete(usage);

        voucher.setUsedCount(voucher.getUsedCount() - 1);
    }

    private BigDecimal calculateDiscount(Voucher voucher, BigDecimal orderTotal) {

        if (orderTotal == null || orderTotal.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal discount;

        switch (voucher.getType()) {

            case FIXED_AMOUNT -> {
                discount = voucher.getDiscountValue();
            }

            case PERCENTAGE -> {
                // discount = orderTotal * percent / 100
                discount = orderTotal
                        .multiply(voucher.getDiscountValue())
                        .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            }

            default -> throw new IllegalStateException(
                    "Unsupported voucher type: " + voucher.getType()
            );
        }

        // Không cho giảm quá tổng tiền
        if (discount.compareTo(orderTotal) > 0) {
            discount = orderTotal;
        }

        // Áp dụng maxDiscountAmount nếu có
        if (voucher.getMaxDiscountAmount() != null &&
                discount.compareTo(voucher.getMaxDiscountAmount()) > 0) {
            discount = voucher.getMaxDiscountAmount();
        }

        return discount.max(BigDecimal.ZERO);
    }

}
