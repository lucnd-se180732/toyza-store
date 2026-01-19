package com.toyza.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItemResponseDTO {

    private UUID id;
    private UUID toyId;
    private String toyName;
    private Integer quantity;

}
