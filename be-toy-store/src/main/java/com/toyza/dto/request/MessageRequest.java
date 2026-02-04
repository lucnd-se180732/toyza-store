package com.toyza.dto.request;

import com.toyza.enums.SenderType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageRequest {

    private UUID conversationId;

    private UUID senderId;

    private SenderType senderType; // CUSTOMER | STAFF

    private String content;

    private List<String> attachmentUrls;
}
