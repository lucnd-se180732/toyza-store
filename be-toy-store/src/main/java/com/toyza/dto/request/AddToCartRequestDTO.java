package com.toyza.dto.request;

import com.toyza.enums.CartStatus;
import jakarta.validation.constraints.NotNull;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddToCartRequestDTO {

    private UUID toyId;
    private Integer quantity;

}