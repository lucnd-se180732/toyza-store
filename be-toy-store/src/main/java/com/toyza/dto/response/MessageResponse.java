package com.toyza.dto.response;

import com.toyza.enums.SenderType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageResponse {

    private UUID id;

    private UUID conversationId;

    private SenderType senderType; // CUSTOMER / STAFF

    private UUID senderId;

    private String content;

    private List<String> attachmentUrls;

    private LocalDateTime createdAt;
}
