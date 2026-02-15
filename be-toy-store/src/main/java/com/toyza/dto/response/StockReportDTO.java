package com.toyza.dto.response;

import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StockReportDTO {

    private UUID branchId;
    private String branchName;
    private Integer totalItems;
    private Integer totalQuantity;
    private Integer lowStockItemsCount;
    private Integer outOfStockItemsCount;
    private List<InventoryDetailResponseDTO> inventoryDetails;
}
