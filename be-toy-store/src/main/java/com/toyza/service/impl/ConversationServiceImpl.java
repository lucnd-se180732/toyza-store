package com.toyza.service.impl;

import com.toyza.entity.Conversation;
import com.toyza.enums.ConversationStatus;
import com.toyza.exception.BusinessException;
import com.toyza.exception.ResourceNotFoundException;
import com.toyza.repository.ConversationRepository;
import com.toyza.service.interfaces.ConversationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ConversationServiceImpl implements ConversationService {

    private final ConversationRepository conversationRepository;

    @Override
    public UUID openConversation(UUID customerId) {
        Conversation conversation = Conversation.builder()
                .customerId(customerId)
                .status(ConversationStatus.OPEN)
                .build();

        conversationRepository.save(conversation);
        return conversation.getId();
    }

    @Override
    public void assignStaff(UUID conversationId, UUID staffId) {
        Conversation conversation = getById(conversationId);

        if (conversation.getStatus() != ConversationStatus.OPEN) {
            throw new BusinessException("Conversation is not open");
        }
        if (conversation.getStaffId() != null) {
            throw new BusinessException("Conversation already assigned");
        }

        conversation.setStaffId(staffId);
    }

    @Override
    public void closeConversation(UUID conversationId) {
        Conversation conversation = getById(conversationId);

        if (conversation.getStatus() != ConversationStatus.OPEN) {
            throw new BusinessException("Conversation already closed");
        }

        conversation.setStatus(ConversationStatus.CLOSED);
        conversation.setClosedAt(LocalDateTime.now());
    }

    @Override
    @Transactional(readOnly = true)
    public Conversation getById(UUID conversationId) {
        return conversationRepository.findById(conversationId)
                .orElseThrow(() -> new ResourceNotFoundException("Conversation not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Conversation> getOpenConversations() {
        return conversationRepository.findByStatus(ConversationStatus.OPEN.toString());
    }
}


