package com.toyza.service.impl;

import com.toyza.config.paypal.PayPalProperties;
import com.toyza.dto.PaymentWebhookResult;
import com.toyza.dto.request.PaymentGatewayRequest;
import com.toyza.dto.response.PaymentGatewayResponse;
import com.toyza.dto.response.PaymentResponse;
import com.toyza.entity.Order;
import com.toyza.entity.Payment;
import com.toyza.enums.PaymentMethod;
import com.toyza.enums.PaymentProvider;
import com.toyza.enums.PaymentStatus;
import com.toyza.exception.PaymentException;
import com.toyza.payment.gateway.PaymentGateway;
import com.toyza.payment.gateway.PaymentGatewayFactory;
import com.toyza.repository.OrderRepository;
import com.toyza.repository.PaymentRepository;
import com.toyza.service.interfacces.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentGatewayFactory gatewayFactory;
    private final PayPalProperties payPalProperties;

    @Override
    public PaymentResponse createOnlinePayment(
            UUID orderId,
            PaymentProvider provider,
            UUID userId
    ) {

        String transactionCode = UUID.randomUUID().toString();
        Order order = validateOrder(orderId, userId);

        // idempotency: 1 order + 1 provider
        paymentRepository.findByOrderAndPaymentProvider(order, provider)
                .filter(p -> p.getStatus() == PaymentStatus.SUCCESS)
                .ifPresent(p -> {
                    throw new PaymentException("Payment already successful");
                });

        PaymentGateway gateway = gatewayFactory.get(provider);

        PaymentGatewayResponse gatewayResponse =
                gateway.createPayment(
                        PaymentGatewayRequest.builder()
                                .transactionCode(transactionCode)
                                .orderId(orderId)
                                .amount(order.getTotalPrice())
                                .returnUrl(payPalProperties.getReturnUrl())
                                .cancelUrl(payPalProperties.getCancelUrl())
                                .build()
                );

        Payment payment = Payment.builder()
                .order(order)
                .user(order.getUser())
                .amount(order.getTotalPrice())
                .paymentMethod(PaymentMethod.ONLINE)
                .paymentProvider(provider)
                .transactionCode(transactionCode)
                .status(PaymentStatus.PENDING)
                .build();

        paymentRepository.save(payment);

        return PaymentResponse.builder()
                .id(payment.getId())
                .amount(payment.getAmount())
                .method(payment.getPaymentMethod())
                .status(payment.getStatus().toString())
                .redirectUrl(gatewayResponse.getRedirectUrl())
                .build();
    }

    @Override
    public void capturePayment(
            PaymentProvider provider,
            String transactionCode
    ) {
        Payment payment = paymentRepository
                .findByTransactionCode(transactionCode)
                .orElseThrow(() -> new PaymentException("Payment not found"));

        if (payment.getStatus() == PaymentStatus.SUCCESS) {
            return;
        }
        PaymentGateway gateway = gatewayFactory.get(provider);
        gateway.capturePayment(transactionCode);

    }

    @Override
    @Transactional
    public void handleWebhook(
            PaymentProvider provider,
            Map<String, Object> payload
    ) {

        PaymentGateway gateway = gatewayFactory.get(provider);
        PaymentWebhookResult result = gateway.parseWebhook(payload);
        if (result == null) {
            return;
        }

        Payment payment = paymentRepository
                .findByTransactionCode(result.getTransactionCode())
                .orElseThrow(() -> new PaymentException("Payment not found"));

        // idempotent
        if (payment.getStatus() == PaymentStatus.SUCCESS) {
            return;
        }

        // verify amount
        if (payment.getAmount().compareTo(result.getAmount()) != 0) {
            throw new PaymentException("Amount mismatch");
        }

        if (result.isSuccess()) {
            payment.setStatus(PaymentStatus.SUCCESS);
            payment.setProviderTransactionId(result.getProviderTransactionId());
            payment.setPaidAt(LocalDateTime.now());
            payment.getOrder().markPaid();
        } else {
            payment.setStatus(PaymentStatus.FAILED);
            payment.getOrder().markPaymentFailed();
        }

        paymentRepository.save(payment);
    }


    @Override
    public void cancelPayment(PaymentProvider provider, String transactionCode) {
        Payment payment = paymentRepository
                .findByTransactionCode(transactionCode)
                .orElseThrow(() -> new PaymentException("Payment not found"));

        if (payment.getStatus() == PaymentStatus.SUCCESS) {
            return;
        }

        if (payment.getStatus() == PaymentStatus.CANCELLED) {
            return;
        }

        payment.setStatus(PaymentStatus.CANCELLED);
    }

    private Order validateOrder(UUID orderId, UUID userId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new PaymentException("Order not found"));

        if (!order.getUser().getId().equals(userId)) {
            throw new PaymentException("Access denied");
        }
        return order;
    }
}
