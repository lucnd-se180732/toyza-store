package com.toyza.dto.response;

import com.toyza.enums.CartStatus;
import lombok.*;

import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartResponseDTO {
    private UUID id;
    private CartStatus status;
    private UUID userId;
    private Set<OrderItemResponseDTO> orderItem;

}