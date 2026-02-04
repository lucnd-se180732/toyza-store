package com.toyza.service.interfaces;

import com.toyza.dto.request.MessageRequest;
import com.toyza.dto.response.MessageResponse;

import java.util.List;
import java.util.UUID;

public interface MessageService {

    MessageResponse sendMessage(MessageRequest request);

    List<MessageResponse> getMessages(UUID conversationId);
}
