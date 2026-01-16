package com.toyza.repository;

import com.toyza.entity.Order;
import com.toyza.entity.Payment;
import com.toyza.enums.PaymentProvider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {

    Optional<Payment> findByOrderAndPaymentProvider(Order order, PaymentProvider paymentProvider);

    Optional<Payment> findByTransactionCode(String transactionCode);
}
