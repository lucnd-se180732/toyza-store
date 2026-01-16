package com.toyza.payment.gateway.paypal;

import com.paypal.core.PayPalHttpClient;
import com.paypal.http.HttpResponse;
import com.paypal.orders.*;
import com.toyza.config.paypal.PayPalProperties;
import com.toyza.dto.PaymentWebhookResult;
import com.toyza.dto.request.PaymentGatewayRequest;
import com.toyza.dto.response.PaymentGatewayResponse;
import com.toyza.enums.PaymentProvider;
import com.toyza.exception.PaymentException;
import com.toyza.payment.gateway.PaymentGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class PaypalGateway implements PaymentGateway {

    private final PayPalHttpClient payPalHttpClient;
    private final PayPalProperties payPalProperties;

    @Override
    public PaymentProvider getProvider() {
        return PaymentProvider.PAYPAL;
    }

    /**
     * CREATE PAYMENT → trả approval_url cho FE
     */
    @Override
    public PaymentGatewayResponse createPayment(
            PaymentGatewayRequest request
    ) {
        try {
            // Convert VND → USD
            BigDecimal usdAmount = request.getAmount()
                    .divide(payPalProperties.getRateVndUsd(), 2, RoundingMode.HALF_UP);

            OrderRequest orderRequest = new OrderRequest();
            orderRequest.checkoutPaymentIntent("CAPTURE");

            orderRequest.applicationContext(
                    new ApplicationContext()
                            .returnUrl(request.getReturnUrl())
                            .cancelUrl(request.getCancelUrl())
            );

            orderRequest.purchaseUnits(List.of(
                    new PurchaseUnitRequest()
                            .customId(request.getTransactionCode())
                            .amountWithBreakdown(
                                    new AmountWithBreakdown()
                                            .currencyCode("USD")
                                            .value(usdAmount.toString())
                            )
            ));

            OrdersCreateRequest createRequest = new OrdersCreateRequest();
            createRequest.requestBody(orderRequest);

            HttpResponse<Order> response =
                    payPalHttpClient.execute(createRequest);

            Order order = response.result();

            String approvalUrl = order.links().stream()
                    .filter(l -> "approve".equalsIgnoreCase(l.rel()))
                    .findFirst()
                    .orElseThrow(() ->
                            new PaymentException("PayPal approval url not found"))
                    .href();

            return PaymentGatewayResponse.builder()
                    .transactionCode(request.getTransactionCode())
                    .redirectUrl(approvalUrl)
                    .build();

        } catch (Exception e) {
            throw new PaymentException("Failed to create PayPal payment");
        }
    }

    /**
     * CAPTURE PAYMENT – khi PayPal redirect return-url
     */
    @Override
    public void capturePayment(String transactionCode) {
        try {
            OrdersCaptureRequest request =
                    new OrdersCaptureRequest(transactionCode);

            payPalHttpClient.execute(request);

        } catch (Exception e) {
            throw new PaymentException("Failed to capture PayPal payment");
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public PaymentWebhookResult parseWebhook(Map<String, Object> payload) {

        String eventType = (String) payload.get("event_type");
        if (!"CHECKOUT.ORDER.COMPLETED".equals(eventType)) {
            return null;
        }

        Map<String, Object> resource =
                (Map<String, Object>) payload.get("resource");


        Map<String, Object> pu = ((List<Map<String, Object>>) resource.get("purchase_units")).get(0);

        String transactionCode = (String) pu.get("custom_id");

        Map<String, Object> capture =
                ((List<Map<String, Object>>)
                        ((Map<String, Object>) pu.get("payments")).get("captures")
                ).get(0);

        String value = (String)
                ((Map<String, Object>) capture.get("amount")).get("value");

        BigDecimal amount = new BigDecimal(value);

        String providerTxnId = (String) capture.get("id");


        return PaymentWebhookResult.builder()
                .providerTransactionId(providerTxnId)
                .transactionCode(transactionCode)
                .amount(amount)
                .success(true)
                .build();
    }

}