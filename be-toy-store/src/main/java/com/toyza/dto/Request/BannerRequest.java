package com.toyza.dto.Request;

import com.toyza.enums.BannerPosition;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BannerRequest {

    private String imageUrl;

    private String redirectUrl;

    private BannerPosition position;

    private Integer priority;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Boolean active;
}

