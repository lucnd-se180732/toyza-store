package com.toyza.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PublicBannerResponse {

    private String imageUrl;

    private String redirectUrl;

    private Integer priority;
}