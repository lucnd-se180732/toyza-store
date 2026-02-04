package com.toyza.service.impl;

import com.corundumstudio.socketio.SocketIOServer;
import com.toyza.dto.request.MessageRequest;
import com.toyza.dto.response.MessageResponse;
import com.toyza.entity.Conversation;
import com.toyza.entity.Message;
import com.toyza.enums.ConversationStatus;
import com.toyza.enums.SenderType;
import com.toyza.exception.BusinessException;
import com.toyza.exception.ResourceNotFoundException;
import com.toyza.repository.ConversationRepository;
import com.toyza.repository.MessageRepository;
import com.toyza.service.interfaces.MessageService;
import com.toyza.service.interfaces.StaffAssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MessageServiceImpl implements MessageService {

    private final SocketIOServer socketIOServer;
    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;
    private final StaffAssignmentService staffAssignmentService; // interface, impl sau

    @Override
    public MessageResponse sendMessage(MessageRequest request) {

        Conversation conversation = conversationRepository.findById(request.getConversationId())
                .orElseThrow(() -> new ResourceNotFoundException("Conversation not found"));

        if (conversation.getStatus() != ConversationStatus.OPEN) {
            throw new BusinessException("Conversation is closed");
        }

        // Auto-assign staff khi CUSTOMER gửi message đầu tiên
        if (request.getSenderType() == SenderType.CUSTOMER
                && conversation.getStaffId() == null) {

            UUID staffId = staffAssignmentService.findLeastBusyOnlineStaff();
            conversation.setStaffId(staffId);
        }

        // Validate sender
        validateSender(conversation, request);

        // Validate content
        if ((request.getContent() == null || request.getContent().isBlank())
                && (request.getAttachmentUrls() == null || request.getAttachmentUrls().isEmpty())) {
            throw new BusinessException("Message must have content or attachment");
        }

        Message message = Message.builder()
                .conversation(conversation)
                .senderType(request.getSenderType())
                .senderId(request.getSenderId())
                .content(request.getContent())
                .attachmentUrls(request.getAttachmentUrls())
                .build();

        messageRepository.save(message);

        socketIOServer.getAllClients().forEach(client -> {
            client.sendEvent("new_message_" + conversation.getId(), mapToResponse(message));
        });

        return mapToResponse(message);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MessageResponse> getMessages(UUID conversationId) {

        if (!conversationRepository.existsById(conversationId)) {
            throw new ResourceNotFoundException("Conversation not found");
        }

        return messageRepository
                .findByConversationIdOrderByCreatedAtAsc(conversationId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private void validateSender(Conversation conversation, MessageRequest request) {

        if (request.getSenderType() == SenderType.CUSTOMER) {
            if (!request.getSenderId().equals(conversation.getCustomerId())) {
                throw new BusinessException("Customer not in this conversation");
            }
            return;
        }

        if (request.getSenderType() == SenderType.STAFF) {
            if (conversation.getStaffId() == null) {
                throw new BusinessException("Conversation not assigned");
            }
            if (!request.getSenderId().equals(conversation.getStaffId())) {
                throw new BusinessException("Staff not assigned to this conversation");
            }
            return;
        }

        throw new BusinessException("Invalid sender type");
    }

    private MessageResponse mapToResponse(Message message) {
        return MessageResponse.builder()
                .id(message.getId())
                .conversationId(message.getConversation().getId())
                .senderType(message.getSenderType())
                .senderId(message.getSenderId())
                .content(message.getContent())
                .attachmentUrls(message.getAttachmentUrls())
                .createdAt(message.getCreatedAt())
                .build();
    }
}
