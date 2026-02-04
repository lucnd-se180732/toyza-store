package com.toyza.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class FeedbackRequestDTO {
    private UUID toyId;
    private Integer rating;
    private String comment;
}
