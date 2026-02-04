package com.toyza.dto.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class ConversationResponse {
    private UUID conversationId;

    private UUID customerId;

    private UUID staffId; // nullable

    private String status; // OPEN, CLOSED

    private List<MessageResponse> messages;

    private LocalDateTime createdAt;

    private LocalDateTime closedAt;
}