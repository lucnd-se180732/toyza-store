package com.toyza.entity;

import com.toyza.enums.Status;
import com.toyza.enums.VoucherType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "voucher")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Voucher {

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String code;

    private String name;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

    private String description;

    private Integer discountPercentage;

    private BigDecimal discountAmount;

    private BigDecimal maxDiscountAmount;

    private BigDecimal minOrderValue;

    private Integer minQuantityItem;

    private Integer usageLimit;

    private Integer usedCount;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Enumerated(EnumType.STRING)
    private VoucherType type;






}
