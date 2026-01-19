package com.toyza.dto.request;

import lombok.*;

import java.math.BigDecimal;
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
    private UUID categoryId;
}