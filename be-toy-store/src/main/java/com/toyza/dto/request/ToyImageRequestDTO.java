package com.toyza.dto.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ToyImageRequestDTO {
    private String imageUrl;
    private Boolean isPrimary;
}
