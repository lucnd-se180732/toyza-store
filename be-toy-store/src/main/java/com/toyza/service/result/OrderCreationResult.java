package com.toyza.service.result;

import com.toyza.entity.Order;

public record OrderCreationResult(
        Order order,
        VoucherValidationResult voucherResult
) {}
