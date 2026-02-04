package com.toyza.service.interfaces;

import com.toyza.entity.Conversation;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ConversationService {

    UUID openConversation(UUID customerId);

    void assignStaff(UUID conversationId, UUID staffId);

    void closeConversation(UUID conversationId);

    Conversation getById(UUID conversationId);

    List<Conversation> getOpenConversations();

}
