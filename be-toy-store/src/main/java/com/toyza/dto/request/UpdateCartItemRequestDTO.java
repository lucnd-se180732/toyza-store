package com.toyza.dto.request;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateCartItemRequestDTO {

    private UUID orderId;
    private Integer quantity;

}