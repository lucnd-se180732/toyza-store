package com.toyza.dto.response;

import com.toyza.dto.request.ToyResponseDTO;
import lombok.*;

import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WishlistResponseDTO {
    private UUID id;
    private Set<ToyResponseDTO> toys;

}
