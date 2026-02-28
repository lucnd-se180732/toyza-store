package com.toyza.dto.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ToyImageResponseDTO {
    private Long id;
    private String imageUrl;
    private Boolean isPrimary;
}
