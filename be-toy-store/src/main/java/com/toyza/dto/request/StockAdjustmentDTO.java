package com.toyza.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StockAdjustmentDTO {

    @NotNull(message = "Toy ID is required")
    private UUID toyId;

    @NotNull(message = "Branch ID is required")
    private UUID branchId;

    @NotNull(message = "Adjustment quantity is required")
    private Integer adjustmentQuantity; // Can be positive (import) or negative (export)

    private String note;
}
