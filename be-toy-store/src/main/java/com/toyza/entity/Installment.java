package com.toyza.entity;

import com.toyza.enums.StatusInstallment;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "installment")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Installment {

    @Id
    @Column(unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne()
    @JoinColumn(name = "id_order")
    private Order order;

    private BigDecimal downPayment;

    private Integer installmentAmount;

    private BigDecimal interestRate;

    private LocalDateTime createdAt;

    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    private StatusInstallment status;

}
