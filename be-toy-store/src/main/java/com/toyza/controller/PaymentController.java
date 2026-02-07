package com.toyza.controller;

import com.toyza.config.PaymentFrontendProperties;
import com.toyza.config.vnpay.VnPayProperties;
import com.toyza.dto.response.PaymentResponse;
import com.toyza.enums.PaymentProvider;
import com.toyza.service.interfaces.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final PaymentFrontendProperties paymentFrontendProperties;


    @PostMapping("/online/{orderId}")
    @PreAuthorize("hasAuthority('PAYMENT_CREATE')")
    public PaymentResponse createOnlinePayment(
            @PathVariable UUID orderId,
            @RequestParam PaymentProvider provider,
            @RequestHeader("X-USER-ID") UUID userId
    ) {
        return paymentService.createOnlinePayment(orderId, provider, userId);
    }


    @GetMapping("/paypal/return")
    public ResponseEntity<Void> paypalReturn() {
        return ResponseEntity.status(302)
                .header("Location", paymentFrontendProperties.getSuccessUrl())
                .build();
    }


    @PostMapping("/paypal/webhook")
    public void paypalWebhook(
            @RequestBody Map<String, Object> payload
    ) {
        paymentService.handleWebhook(PaymentProvider.PAYPAL, payload);
    }



    @GetMapping("/momo/return")
    public ResponseEntity<Void> momoReturn() {
        return ResponseEntity.status(302)
                .header("Location", paymentFrontendProperties.getSuccessUrl())
                .build();
    }



    @PostMapping("/momo/webhook")
    public ResponseEntity<String> momoWebhook(
            @RequestBody Map<String, Object> payload
    ) {
        paymentService.handleWebhook(PaymentProvider.MOMO, payload);
        return ResponseEntity.ok("Payment processing");
    }


    @GetMapping("/vnpay/return")
    public ResponseEntity<Void> vnpayReturn() {
        return ResponseEntity.status(302)
                .header("Location", paymentFrontendProperties.getSuccessUrl())
                .build();
    }


    @PostMapping("/vnpay/webhook")
    public void vnpayWebhook(@RequestParam Map<String, String> params) {
        paymentService.handleWebhook(
                PaymentProvider.VNPAY,
                new HashMap<>(params)
        );
    }
}
