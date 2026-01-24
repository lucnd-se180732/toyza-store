package com.toyza.service.result;

import com.toyza.entity.Voucher;

import java.math.BigDecimal;


public record VoucherValidationResult
        (Voucher voucher,
         BigDecimal discountAmount,
         BigDecimal finalAmount) {


}
