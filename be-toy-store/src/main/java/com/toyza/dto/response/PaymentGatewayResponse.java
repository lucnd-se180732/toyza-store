package com.toyza.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class PaymentGatewayResponse {

    private String redirectUrl;

    private String transactionCode;

}
