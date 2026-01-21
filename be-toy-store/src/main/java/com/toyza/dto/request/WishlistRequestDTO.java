package com.toyza.dto.request;

import lombok.*;

import java.util.Set;
import java.util.UUID;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WishlistRequestDTO {
    private UUID toyId;
}
