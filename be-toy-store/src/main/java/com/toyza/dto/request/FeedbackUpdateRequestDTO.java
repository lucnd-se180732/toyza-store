package com.toyza.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class FeedbackUpdateRequestDTO {
    private Integer rating;
    private String comment;
}
