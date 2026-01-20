package com.toyza.controller;

import com.toyza.config.vnpay.VnPayProperties;
import com.toyza.dto.response.PaymentResponse;
import com.toyza.enums.PaymentProvider;
import com.toyza.service.interfaces.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final VnPayProperties vnPayProperties;


    @PostMapping("/online/{orderId}")
    public PaymentResponse createOnlinePayment(
            @PathVariable UUID orderId,
            @RequestParam PaymentProvider provider,
            @RequestHeader("X-USER-ID") UUID userId
    ) {
        return paymentService.createOnlinePayment(orderId, provider, userId);
    }


    @GetMapping("/paypal/return")
    public String paypalReturn(@RequestParam("token") String token) {
        paymentService.capturePayment(PaymentProvider.PAYPAL, token);
        return "Payment processing";
    }


    @GetMapping("/paypal/cancel")
    public String paypalCancel(@RequestParam("token") String token) {
        paymentService.cancelPayment(PaymentProvider.PAYPAL, token);
        return "Payment cancelled";
    }


    @PostMapping("/paypal/webhook")
    public void paypalWebhook(
            @RequestBody Map<String, Object> payload
    ) {
        paymentService.handleWebhook(PaymentProvider.PAYPAL, payload);
    }



    @GetMapping("/momo/return")
    public String momoReturn(
            @RequestParam(required = false) String orderId,
            @RequestParam(required = false) String resultCode
    ) {

        return "Payment processing";
    }


    @PostMapping("/momo/webhook")
    public ResponseEntity<String> momoWebhook(
            @RequestBody Map<String, Object> payload
    ) {
        paymentService.handleWebhook(PaymentProvider.MOMO, payload);
        return ResponseEntity.ok("Payment processing");
    }

    @PostMapping("/momo/cancel/{transactionCode}")
    public void momoCancel(@PathVariable String transactionCode) {
        paymentService.cancelPayment(PaymentProvider.MOMO, transactionCode);
    }

    @GetMapping("/vnpay/return")
    public String vnpayReturn(@RequestParam Map<String, String> params) {
        paymentService.handleWebhook(
                PaymentProvider.VNPAY,
                new HashMap<>(params)
        );
        return "Payment processing";
    }

    @GetMapping("/vnpay/cancel")
    public String vnpayCancel(@RequestParam("vnp_TxnRef") String txnRef) {
        paymentService.cancelPayment(PaymentProvider.VNPAY, txnRef);
        return "Payment cancelled";
    }

    @PostMapping("/vnpay/webhook")
    public void vnpayWebhook(@RequestParam Map<String, String> params) {
        paymentService.handleWebhook(
                PaymentProvider.VNPAY,
                new HashMap<>(params)
        );
    }
}
