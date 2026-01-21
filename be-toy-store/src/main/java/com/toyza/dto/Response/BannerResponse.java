package com.toyza.dto.Response;

import com.toyza.enums.BannerPosition;
import lombok.*;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BannerResponse {

    private UUID id;

    private String imageUrl;

    private String redirectUrl;

    private BannerPosition position;

    private Integer priority;

    private Boolean active;
}
