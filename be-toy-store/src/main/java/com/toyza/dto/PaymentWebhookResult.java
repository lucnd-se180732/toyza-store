package com.toyza.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class PaymentWebhookResult {
    private String transactionCode;
    private String providerTransactionId;
    private BigDecimal amount;
    private boolean success;
}