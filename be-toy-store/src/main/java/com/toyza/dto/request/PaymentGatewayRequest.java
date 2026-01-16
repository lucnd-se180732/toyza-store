package com.toyza.dto.request;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Builder
public class PaymentGatewayRequest {

    private String transactionCode;

    private UUID orderId;

    private BigDecimal amount;

    private String returnUrl;

    private String cancelUrl;
}
