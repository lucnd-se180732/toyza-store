package com.toyza.dto.response;

import com.toyza.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackResponseDTO {
    private UUID id;
    private Integer rating;
    private String comment;
    private Status status;
    private LocalDateTime created;
    private LocalDateTime updated;
    private String username;
    private Integer likeCount;
    private Integer reportCount;
    private Boolean isApproved;
    private Boolean isLikedByCurrentUser;
    private String sellerReply;
    private LocalDateTime sellerReplyAt;
}
