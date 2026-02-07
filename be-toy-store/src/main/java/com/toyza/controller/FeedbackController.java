package com.toyza.controller;

import com.toyza.dto.request.FeedbackReplyRequestDTO;
import com.toyza.dto.request.FeedbackReportRequestDTO;
import com.toyza.dto.request.FeedbackRequestDTO;
import com.toyza.dto.request.FeedbackUpdateRequestDTO;
import com.toyza.dto.response.FeedbackResponseDTO;
import com.toyza.service.interfaces.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class FeedbackController {

    private final FeedbackService feedbackService;

    // ================= USER APIs =================

    @PostMapping("/feedback")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public ResponseEntity<FeedbackResponseDTO> createFeedback(@RequestBody FeedbackRequestDTO request) {
        FeedbackResponseDTO dto = feedbackService.createFeedback(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping("/feedback/{id}")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public ResponseEntity<FeedbackResponseDTO> updateFeedback(
            @PathVariable String id, 
            @RequestBody FeedbackUpdateRequestDTO request) {
        FeedbackResponseDTO dto = feedbackService.updateFeedback(id, request);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/feedback/{id}")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public ResponseEntity<Void> deleteFeedback(@PathVariable String id) {
        feedbackService.deleteFeedback(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/feedback/toy/{toyId}")
    public ResponseEntity<List<FeedbackResponseDTO>> getByToy(@PathVariable String toyId) {
        return ResponseEntity.ok(feedbackService.getFeedbacksByToy(toyId));
    }

    @GetMapping("/feedback/my")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public ResponseEntity<List<FeedbackResponseDTO>> getMyFeedbacks() {
        return ResponseEntity.ok(feedbackService.getMyFeedbacks());
    }

    @PostMapping("/feedback/{id}/like")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public ResponseEntity<Void> likeFeedback(@PathVariable String id) {
        feedbackService.likeFeedback(id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/feedback/{id}/like")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public ResponseEntity<Void> unlikeFeedback(@PathVariable String id) {
        feedbackService.unlikeFeedback(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/feedback/{id}/report")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public ResponseEntity<Void> reportFeedback(
            @PathVariable String id, 
            @RequestBody FeedbackReportRequestDTO request) {
        feedbackService.reportFeedback(id, request);
        return ResponseEntity.ok().build();
    }

    // ================= SELLER APIs =================

    @PostMapping("/seller/feedback/{id}/reply")
    @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
    public ResponseEntity<FeedbackResponseDTO> replyToFeedback(
            @PathVariable String id, 
            @RequestBody FeedbackReplyRequestDTO request) {
        FeedbackResponseDTO dto = feedbackService.replyToFeedback(id, request);
        return ResponseEntity.ok(dto);
    }

    // ================= ADMIN APIs =================

    @GetMapping("/admin/feedback")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<FeedbackResponseDTO>> adminListAll() {
        return ResponseEntity.ok(feedbackService.getAllFeedbacks());
    }

    @GetMapping("/admin/feedback/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<FeedbackResponseDTO>> getPendingFeedbacks() {
        return ResponseEntity.ok(feedbackService.getPendingFeedbacks());
    }

    @PutMapping("/admin/feedback/{id}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FeedbackResponseDTO> approveFeedback(@PathVariable String id) {
        return ResponseEntity.ok(feedbackService.approveFeedback(id));
    }

    @PutMapping("/admin/feedback/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FeedbackResponseDTO> rejectFeedback(@PathVariable String id) {
        return ResponseEntity.ok(feedbackService.rejectFeedback(id));
    }

    @PutMapping("/admin/feedback/{id}/hide")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FeedbackResponseDTO> hideFeedback(@PathVariable String id) {
        return ResponseEntity.ok(feedbackService.hideFeedback(id));
    }
}
