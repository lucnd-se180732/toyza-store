package com.toyza.dto.response;

import com.toyza.enums.Status;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ToyResponseDTO {
    private UUID id;
    private String name;
    private String description;
    private BigDecimal price;
    private String sku;
    private Status status;
    private UUID categoryId;
    private UUID parentToyId;
    private Set<ToyResponseDTO> childToys;
    private List<ToyImageResponseDTO> toyImages;
}