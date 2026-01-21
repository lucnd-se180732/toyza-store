package com.toyza.dto.Request;

import com.toyza.enums.PromotionScope;
import com.toyza.enums.PromotionType;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PromotionRequest {

    @NotBlank
    private String name;

    @NotNull
    private PromotionType type;

    // ===== Discount config =====

    // For PERCENTAGE
    @Min(1)
    @Max(100)
    private Integer discountPercentage;

    // For FIXED_AMOUNT
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal discountAmount;

    // For BUY_X_GET_Y
    @Min(1)
    private Integer buyQuantity;

    @Min(1)
    private Integer getQuantity;

    // ===== Time =====

    @NotNull
    private LocalDateTime startDate;

    @NotNull
    private LocalDateTime endDate;

    // ===== Control =====

    private Integer priority;

    private Boolean enabled;

    // ===== Scope =====

    @NotNull
    private PromotionScope scope;

    // ===== Target IDs (chỉ 1 trong số này được dùng tùy scope) =====

    private Set<UUID> toyIds;

    private Set<UUID> categoryIds;

    private Set<UUID> branchIds;
}
