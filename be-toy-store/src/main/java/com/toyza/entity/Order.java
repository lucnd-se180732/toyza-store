package com.toyza.entity;

import com.toyza.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "orders")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order {

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_user")
    private User user;

    private LocalDateTime orderDate;

    private Integer totalQuantity;

    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_voucher")
    private Voucher voucher;



    public void markPaid() {
        if (this.status == OrderStatus.PAID) {
            return;
        }
        if (this.status == OrderStatus.CANCELLED) {
            throw new IllegalStateException("Cancelled order cannot be paid");
        }
        this.status = OrderStatus.PAID;
    }

    public void markPaymentFailed() {
        if (this.status == OrderStatus.PAID) {
            throw new IllegalStateException("Cannot fail a paid order");
        }
        if (this.status == OrderStatus.CANCELLED) {
            return;
        }
        this.status = OrderStatus.PAYMENT_FAILED;
    }

    @PrePersist
    public void prePersist() {
        this.orderDate = LocalDateTime.now();
    }



}
