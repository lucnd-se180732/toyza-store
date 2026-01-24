package com.toyza.dto.response;

import com.toyza.enums.PromotionScope;
import com.toyza.enums.PromotionType;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Data
@Builder
public class PromotionResponse {

    private UUID id;

    private String name;

    private PromotionType type;

    private Integer discountPercentage;

    private BigDecimal discountAmount;

    private Integer buyQuantity;
    private Integer getQuantity;

    private LocalDateTime startDate;
    private LocalDateTime endDate;

    private Integer priority;

    private boolean enabled;

    private PromotionScope scope;

    // Thông tin target (chỉ hiển thị ID, tránh load nặng)
    private Set<UUID> toyIds;
    private Set<UUID> categoryIds;
    private Set<UUID> branchIds;
}
