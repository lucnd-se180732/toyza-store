package com.toyza.dto.request;

import com.toyza.enums.VoucherType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class CreateVoucherRequest {
    @NotBlank
    private String code;

    private String name;

    private String description;

    @NotNull
    private VoucherType type;

    @NotNull
    private BigDecimal discountValue;

    private BigDecimal maxDiscountAmount;

    private BigDecimal minOrderValue;

    private Integer minQuantityItem;

    private Integer usageLimit;

    private Integer usagePerUser;

    private Boolean stackable;

    private LocalDateTime startDate;

    private LocalDateTime endDate;
}
