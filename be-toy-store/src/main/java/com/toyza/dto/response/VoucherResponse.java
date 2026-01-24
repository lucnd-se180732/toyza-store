package com.toyza.dto.response;

import com.toyza.enums.Status;
import com.toyza.enums.VoucherType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class VoucherResponse {

    private UUID id;

    private String code;

    private String name;

    private String description;

    private VoucherType type;

    private BigDecimal discountValue;

    private BigDecimal maxDiscountAmount;

    private BigDecimal minOrderValue;

    private Integer minQuantityItem;

    private Status status;

    private LocalDateTime startDate;

    private LocalDateTime endDate;
}
