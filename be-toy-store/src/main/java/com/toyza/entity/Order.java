package com.toyza.entity;

import com.toyza.enums.OrderStatus;
import com.toyza.enums.VoucherType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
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

    private BigDecimal subtotalAmount;   // tổng tiền hàng
    private BigDecimal discountAmount;   // tiền giảm (voucher)
    private BigDecimal shippingFee;      // phí ship
    private BigDecimal finalAmount;      // = subtotal - discount + ship

    private String address;

    private String phoneNumber;

    private String recipientName;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems;


    @Enumerated(EnumType.STRING)
    private OrderStatus status;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "id_voucher")
//    private Voucher voucher;

    private String voucherCode;
    private BigDecimal voucherDiscountAmount;
    private VoucherType voucherType;
    private BigDecimal minOrderValueAtApply;
    private BigDecimal maxDiscountAmountAtApply;



    @PrePersist
    public void prePersist() {
        this.orderDate = LocalDateTime.now();
    }

    /* ===== DOMAIN METHODS ===== */

    public void markPendingPayment() {
        if (status != OrderStatus.CREATED) {
            throw new IllegalStateException("Order not in CREATED state");
        }
        this.status = OrderStatus.PENDING_PAYMENT;
    }

    public void markPaid() {
        if (status != OrderStatus.PENDING_PAYMENT) {
            throw new IllegalStateException("Order not waiting for payment");
        }
        this.status = OrderStatus.PAID;
    }

    public void confirmByStaff() {
        if (status != OrderStatus.PAID) {
            throw new IllegalStateException("Only PAID order can be confirmed");
        }
        this.status = OrderStatus.CONFIRMED;
    }

    public void ship() {
        if (status != OrderStatus.CONFIRMED) {
            throw new IllegalStateException("Order not confirmed");
        }
        this.status = OrderStatus.SHIPPED;
    }

    public void complete() {
        if (status != OrderStatus.SHIPPED) {
            throw new IllegalStateException("Order not shipped");
        }
        this.status = OrderStatus.COMPLETED;
    }

    public void cancel() {
        if (status == OrderStatus.CONFIRMED
                || status == OrderStatus.SHIPPED
                || status == OrderStatus.COMPLETED) {
            throw new IllegalStateException("Cannot cancel order at this stage");
        }
        this.status = OrderStatus.CANCELLED;
    }

}
