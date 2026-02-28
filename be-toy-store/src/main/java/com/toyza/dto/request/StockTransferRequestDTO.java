package com.toyza.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StockTransferRequestDTO {

    @NotNull(message = "Toy ID is required")
    private UUID toyId;

    @NotNull(message = "Source branch ID is required")
    private UUID fromBranchId;

    @NotNull(message = "Destination branch ID is required")
    private UUID toBranchId;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    private String note;
}
