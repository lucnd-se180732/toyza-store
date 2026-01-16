package com.toyza.payment.gateway.momo;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.toyza.config.momo.MoMoProperties;
import com.toyza.dto.PaymentWebhookResult;
import com.toyza.dto.request.PaymentGatewayRequest;
import com.toyza.dto.response.PaymentGatewayResponse;
import com.toyza.enums.PaymentProvider;
import com.toyza.exception.PaymentException;
import com.toyza.payment.gateway.PaymentGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


@Component
@RequiredArgsConstructor
public class MoMoGateway implements PaymentGateway {

    private final MoMoProperties properties;

    private final RestTemplate restTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public PaymentProvider getProvider() {
        return PaymentProvider.MOMO;
    }

    /**
     * CREATE PAYMENT – trả payUrl cho FE
     */
    @Override
    public PaymentGatewayResponse createPayment(PaymentGatewayRequest request) {
        try {
            // orderId = UUID payment (idempotent)
            String reqId = request.getTransactionCode();

            Map<String, Object> raw = new HashMap<>();
            raw.put("partnerCode", properties.getPartnerCode());
            raw.put("accessKey", properties.getAccessKey());
            raw.put("requestId", reqId);
            raw.put("amount", request.getAmount().longValue()); // VND
            raw.put("orderId", reqId);
            raw.put("orderInfo", "ToyZa Order " + reqId);
            raw.put("redirectUrl", properties.getReturnUrl());
            raw.put("ipnUrl", properties.getNotifyUrl());
            raw.put("requestType", properties.getRequestType());
            raw.put("extraData", "");
            raw.put("lang", "vi");;

            // 1️⃣ Build rawSignature theo spec MoMo (THỨ TỰ RẤT QUAN TRỌNG)
            String rawSignature =
                    "accessKey=" + properties.getAccessKey()
                            + "&amount=" + raw.get("amount")
                            + "&extraData="
                            + "&ipnUrl=" + properties.getNotifyUrl()
                            + "&orderId=" + reqId
                            + "&orderInfo=" + raw.get("orderInfo")
                            + "&partnerCode=" + properties.getPartnerCode()
                            + "&redirectUrl=" + properties.getReturnUrl()
                            + "&requestId=" + reqId
                            + "&requestType=" + properties.getRequestType();

            // 2️⃣ Ký HMAC SHA256
            String signature = hmacSHA256(rawSignature, properties.getSecretKey());
            raw.put("signature", signature);

            // 3️⃣ Call MoMo API
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> entity =
                    new HttpEntity<>(raw, headers);

            ResponseEntity<Map> response =
                    restTemplate.exchange(
                            properties.getEndpoint(),
                            HttpMethod.POST,
                            entity,
                            Map.class
                    );

            Map<String, Object> body = response.getBody();
            if (body == null || body.get("payUrl") == null) {
                throw new PaymentException("MoMo create payment failed");
            }

            return PaymentGatewayResponse.builder()
                    .transactionCode(request.getTransactionCode())
                    .redirectUrl(body.get("payUrl").toString())
                    .build();

        } catch (Exception e) {
            throw new PaymentException("MoMo create payment error");
        }
    }

    /**
     * MoMo KHÔNG có capture – bỏ qua
     */
    @Override
    public void capturePayment(String transactionCode) {
        // NO-OP (MoMo dùng webhook)
    }

    @Override
    public PaymentWebhookResult parseWebhook(Map<String, Object> payload) {

        // 1️⃣ Lấy signature từ payload
        String momoSignature = (String) payload.get("signature");
        if (momoSignature == null) {
            throw new PaymentException("Missing MoMo signature");
        }

        // 2️⃣ Build rawSignature THEO ĐÚNG SPEC MOMO
        String rawSignature =
                "accessKey=" + properties.getAccessKey()
                        + "&amount=" + payload.get("amount")
                        + "&extraData=" + payload.getOrDefault("extraData", "")
                        + "&message=" + payload.get("message")
                        + "&orderId=" + payload.get("orderId")
                        + "&orderInfo=" + payload.get("orderInfo")
                        + "&orderType=" + payload.get("orderType")
                        + "&partnerCode=" + payload.get("partnerCode")
                        + "&payType=" + payload.get("payType")
                        + "&requestId=" + payload.get("requestId")
                        + "&responseTime=" + payload.get("responseTime")
                        + "&resultCode=" + payload.get("resultCode")
                        + "&transId=" + payload.get("transId");


        String expectedSignature =
                hmacSHA256(rawSignature, properties.getSecretKey());

        if (!MessageDigest.isEqual(
                momoSignature.getBytes(StandardCharsets.UTF_8),
                expectedSignature.getBytes(StandardCharsets.UTF_8))) {
            throw new PaymentException("Invalid MoMo signature");
        }


        String transactionCode = (String) payload.get("orderId");
        int resultCode = Integer.parseInt(payload.get("resultCode").toString());
        BigDecimal amount = new BigDecimal(payload.get("amount").toString());
        String providerTxnId = payload.get("transId").toString();


        return PaymentWebhookResult.builder()
                .providerTransactionId(providerTxnId)
                .transactionCode(transactionCode)
                .amount(amount)
                .success(resultCode == 0)
                .build();
    }


    private String hmacSHA256(String data, String secret) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] rawHmac = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));

            StringBuilder hex = new StringBuilder(2 * rawHmac.length);
            for (byte b : rawHmac) {
                hex.append(String.format("%02x", b & 0xff));
            }
            return hex.toString();
        } catch (Exception e) {
            throw new PaymentException("Failed to generate MoMo signature");
        }
    }
}
