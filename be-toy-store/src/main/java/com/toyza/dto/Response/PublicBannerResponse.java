package com.toyza.dto.Response;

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