package com.toyza.dto.request;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ToyRequestDTO {
    private String name;
    private String description;
    private BigDecimal price;
    private String sku;
    private String status;
    private UUID categoryId;
    private UUID parentToyId;
    private List<ToyImageRequestDTO> toyImages;
}