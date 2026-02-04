package com.toyza.controller;

import com.toyza.dto.request.MessageRequest;
import com.toyza.dto.response.MessageResponse;
import com.toyza.service.interfaces.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    /**
     * Gửi message trong conversation
     */
    @PostMapping
    public ResponseEntity<MessageResponse> sendMessage(
            @RequestBody @Valid MessageRequest request
    ) {
        MessageResponse response =
                messageService.sendMessage(request);

        return ResponseEntity.ok(response);
    }

    /**
     * Lấy toàn bộ message của conversation
     */
    @GetMapping("/{conversationId}")
    public ResponseEntity<List<MessageResponse>> getMessages(
            @PathVariable UUID conversationId
    ) {
        List<MessageResponse> messages =
                messageService.getMessages(conversationId);

        return ResponseEntity.ok(messages);
    }
}
