package com.toyza.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.toyza.enums.PaymentMethod;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PaymentResponse {

    private UUID id;

    private BigDecimal amount;

    private PaymentMethod method;

    private String status;

    private LocalDateTime paidAt;

    private String redirectUrl;
}
