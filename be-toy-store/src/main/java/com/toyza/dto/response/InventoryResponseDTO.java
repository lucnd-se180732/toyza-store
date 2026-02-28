package com.toyza.dto.response;

import com.toyza.enums.Status;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InventoryResponseDTO {

    private UUID id;
    private UUID toyId;
    private UUID branchId;
    private Integer quantity;
    private Status status;
}
