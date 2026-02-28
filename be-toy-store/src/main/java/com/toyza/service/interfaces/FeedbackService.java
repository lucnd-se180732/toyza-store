package com.toyza.service.interfaces;

import com.toyza.dto.request.FeedbackReplyRequestDTO;
import com.toyza.dto.request.FeedbackReportRequestDTO;
import com.toyza.dto.request.FeedbackRequestDTO;
import com.toyza.dto.request.FeedbackUpdateRequestDTO;
import com.toyza.dto.response.FeedbackResponseDTO;

import java.util.List;

public interface FeedbackService {
    // USER APIs
    FeedbackResponseDTO createFeedback(FeedbackRequestDTO request);
    FeedbackResponseDTO updateFeedback(String feedbackId, FeedbackUpdateRequestDTO request);
    void deleteFeedback(String feedbackId);
    List<FeedbackResponseDTO> getFeedbacksByToy(String toyId);
    List<FeedbackResponseDTO> getMyFeedbacks();
    void likeFeedback(String feedbackId);
    void unlikeFeedback(String feedbackId);
    void reportFeedback(String feedbackId, FeedbackReportRequestDTO request);
    
    // SELLER APIs
    FeedbackResponseDTO replyToFeedback(String feedbackId, FeedbackReplyRequestDTO request);
    
    // ADMIN APIs
    List<FeedbackResponseDTO> getPendingFeedbacks();
    FeedbackResponseDTO approveFeedback(String feedbackId);
    FeedbackResponseDTO rejectFeedback(String feedbackId);
    FeedbackResponseDTO hideFeedback(String feedbackId);
    List<FeedbackResponseDTO> getAllFeedbacks();
}
