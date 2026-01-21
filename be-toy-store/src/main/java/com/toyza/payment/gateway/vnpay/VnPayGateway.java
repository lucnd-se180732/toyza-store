package com.toyza.payment.gateway.vnpay;

import com.toyza.config.vnpay.VnPayProperties;
import com.toyza.dto.PaymentWebhookResult;
import com.toyza.dto.request.PaymentGatewayRequest;
import com.toyza.dto.response.PaymentGatewayResponse;
import com.toyza.enums.PaymentProvider;
import com.toyza.exception.PaymentException;
import com.toyza.payment.gateway.PaymentGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Component
@RequiredArgsConstructor
public class VnPayGateway implements PaymentGateway {

    private final VnPayProperties props;

    @Override
    public PaymentProvider getProvider() {
        return PaymentProvider.VNPAY;
    }


    @Override
    public PaymentGatewayResponse createPayment(PaymentGatewayRequest request) {
        try {
            String orderId = request.getTransactionCode();
            long amount = request.getAmount().longValue() * 100;

            String createDate = ZonedDateTime.now(ZoneId.of("Asia/Ho_Chi_Minh"))
                    .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

            Map<String, String> params = new HashMap<>();
            params.put("vnp_Version", props.getVersion());
            params.put("vnp_Command", props.getCommand());
            params.put("vnp_TmnCode", props.getTmnCode());
            params.put("vnp_Amount", String.valueOf(amount));
            params.put("vnp_CurrCode", props.getCurrCode());
            params.put("vnp_TxnRef", orderId);
            params.put("vnp_OrderInfo", "ToyZa Order " + orderId);
            params.put("vnp_OrderType", "other");
            params.put("vnp_Locale", props.getLocale());
            params.put("vnp_ReturnUrl", props.getReturnUrl());
            params.put("vnp_IpAddr", "127.0.0.1");
            params.put("vnp_CreateDate", createDate);

            // sort params
            List<String> fieldNames = new ArrayList<>(params.keySet());
            Collections.sort(fieldNames);

            StringBuilder hashData = new StringBuilder();
            StringBuilder query = new StringBuilder();

            for (String field : fieldNames) {
                String value = params.get(field);
                if (value != null && !value.isEmpty()) {
                    hashData.append(field).append('=').append(value).append('&');
                    query.append(URLEncoder.encode(field, StandardCharsets.UTF_8))
                            .append('=')
                            .append(URLEncoder.encode(value, StandardCharsets.UTF_8))
                            .append('&');
                }
            }

            hashData.setLength(hashData.length() - 1);
            query.setLength(query.length() - 1);

            String secureHash = hmacSHA512(props.getHashSecret(), hashData.toString());

            String redirectUrl = UriComponentsBuilder
                    .fromHttpUrl(props.getPayUrl())
                    .query(query.toString())
                    .queryParam("vnp_SecureHash", secureHash)
                    .build(true)
                    .toUriString();

            return PaymentGatewayResponse.builder()
                    .transactionCode(request.getTransactionCode())
                    .redirectUrl(redirectUrl)
                    .build();

        } catch (Exception e) {
            throw new PaymentException("VNPAY create payment failed");
        }
    }


    @Override
    public void capturePayment(String transactionCode) {
        // NO-OP
    }


    @Override
    public PaymentWebhookResult parseWebhook(Map<String, Object> payload) {

        String transactionCode = (String) payload.get("vnp_TxnRef");
        String responseCode = (String) payload.get("vnp_ResponseCode");
        boolean success = "00".equals(responseCode);

        BigDecimal amount = new BigDecimal(payload.get("vnp_Amount").toString())
                .divide(BigDecimal.valueOf(100));

        String providerTxnId = payload.get("vnp_TransactionNo").toString();


        return PaymentWebhookResult.builder()
                .providerTransactionId(providerTxnId)
                .transactionCode(transactionCode)
                .amount(amount)
                .success(success)
                .build();
    }

    private String hmacSHA512(String key, String data) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-512");
        md.update((key + data).getBytes(StandardCharsets.UTF_8));
        byte[] bytes = md.digest();
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) sb.append(String.format("%02x", b));
        return sb.toString();
    }
}