package com.toyza.dto.request;

import com.toyza.enums.Status;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InventoryRequestDTO {

    @NotNull(message = "Toy ID is required")
    private UUID toyId;

    @NotNull(message = "Branch ID is required")
    private UUID branchId;

    @NotNull(message = "Quantity is required")
    @Min(value = 0, message = "Quantity must be at least 0")
    private Integer quantity;

    @NotNull(message = "Status is required")
    private Status status;
}
