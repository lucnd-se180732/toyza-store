package com.toyza.repository;

import com.toyza.entity.Order;
import com.toyza.entity.Payment;
import com.toyza.enums.PaymentProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;


@Repository
public interface PaymentRepository extends JpaRepository<Payment, UUID> {

    Optional<Payment> findByOrderAndPaymentProvider(Order order, PaymentProvider paymentProvider);

    Optional<Payment> findByTransactionCode(String transactionCode);
}
