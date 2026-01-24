package com.toyza.service.interfaces;

import com.toyza.dto.request.CreateVoucherRequest;
import com.toyza.dto.request.UpdateVoucherRequest;
import com.toyza.dto.response.VoucherResponse;
import com.toyza.service.result.VoucherValidationResult;
import com.toyza.entity.Voucher;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface VoucherService {

    VoucherResponse create(CreateVoucherRequest request);

    VoucherResponse update(UUID id, UpdateVoucherRequest request);

    VoucherResponse getById(UUID id);

    List<VoucherResponse> getAll();



    VoucherValidationResult validateVoucher(
            String code,
            UUID userId,
            BigDecimal orderTotal,
            int totalItemQuantity
    );


    void applyVoucher(
            Voucher voucher,
            UUID userId,
            UUID orderId,
            BigDecimal orderTotal
    );


    void rollbackVoucher(UUID orderId);

}
