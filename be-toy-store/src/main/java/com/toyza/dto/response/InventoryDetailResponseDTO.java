package com.toyza.dto.response;

import com.toyza.enums.Status;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InventoryDetailResponseDTO {

    private UUID id;
    private Integer quantity;
    private Status status;

    // Toy information
    private UUID toyId;
    private String toyName;
    private String toySku;
    private BigDecimal toyPrice;

    // Branch information
    private UUID branchId;
    private String branchName;
    private String branchAddress;
}
