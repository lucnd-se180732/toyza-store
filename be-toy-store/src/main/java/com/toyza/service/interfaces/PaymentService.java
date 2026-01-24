package com.toyza.service.interfaces;

import com.toyza.dto.response.PaymentResponse;
import com.toyza.enums.PaymentProvider;

import java.util.Map;
import java.util.UUID;

public interface PaymentService {

    PaymentResponse createOnlinePayment(
            UUID orderId,
            PaymentProvider provider,
            UUID userId
    );

    void capturePayment(
            PaymentProvider provider,
            String transactionCode
    );

    void handleWebhook(
            PaymentProvider provider,
            Map<String, Object> payload
    );

//    void cancelPayment(
//            PaymentProvider provider,
//            String transactionCode
//    );
}
