package com.toyza.payment.gateway;

import com.toyza.dto.PaymentWebhookResult;
import com.toyza.dto.request.PaymentGatewayRequest;
import com.toyza.dto.response.PaymentGatewayResponse;
import com.toyza.enums.PaymentProvider;

import java.util.Map;

public interface PaymentGateway {

    PaymentProvider getProvider();

    PaymentGatewayResponse createPayment(PaymentGatewayRequest request);

    void capturePayment(String transactionCode);

    PaymentWebhookResult parseWebhook(Map<String, Object> payload);
}
