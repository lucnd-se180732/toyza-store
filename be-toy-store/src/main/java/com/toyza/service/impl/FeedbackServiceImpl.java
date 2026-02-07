package com.toyza.service.impl;

import com.toyza.dto.request.FeedbackReplyRequestDTO;
import com.toyza.dto.request.FeedbackReportRequestDTO;
import com.toyza.dto.request.FeedbackRequestDTO;
import com.toyza.dto.request.FeedbackUpdateRequestDTO;
import com.toyza.dto.response.FeedbackResponseDTO;
import com.toyza.entity.FeedBack;
import com.toyza.entity.FeedbackLike;
import com.toyza.entity.FeedbackReport;
import com.toyza.entity.Toys;
import com.toyza.entity.User;
import com.toyza.enums.Status;
import com.toyza.mapper.FeedbackMapper;
import com.toyza.repository.FeedBackRepository;
import com.toyza.repository.FeedbackLikeRepository;
import com.toyza.repository.FeedbackReportRepository;
import com.toyza.repository.ToysRepository;
import com.toyza.security.SecurityUtils;
import com.toyza.service.interfaces.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FeedbackServiceImpl implements FeedbackService {

    private final FeedBackRepository feedBackRepository;
    private final FeedbackLikeRepository feedbackLikeRepository;
    private final FeedbackReportRepository feedbackReportRepository;
    private final ToysRepository toysRepository;

    // ================= USER APIs =================

    @Override
    @Transactional
    public FeedbackResponseDTO createFeedback(FeedbackRequestDTO request) {
        User currentUser = SecurityUtils.currentUser();
        
        FeedBack fb = new FeedBack();
        fb.setRating(request.getRating());
        fb.setComment(request.getComment());
        fb.setCreated(LocalDateTime.now());
        fb.setStatus(Status.ACTIVE);
        fb.setIsApproved(false);
        fb.setLikeCount(0);
        fb.setReportCount(0);
        fb.setUser(currentUser);

        Toys toy = toysRepository.findById(request.getToyId())
                .orElseThrow(() -> new IllegalArgumentException("Toy not found"));
        fb.setToys(toy);

        FeedBack saved = feedBackRepository.save(fb);
        return FeedbackMapper.toDto(saved);
    }

    @Override
    @Transactional
    public FeedbackResponseDTO updateFeedback(String feedbackId, FeedbackUpdateRequestDTO request) {
        UUID id = UUID.fromString(feedbackId);
        UUID currentUserId = SecurityUtils.currentUserId();
        
        FeedBack fb = feedBackRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Feedback not found"));
        
        if (!fb.getUser().getId().equals(currentUserId)) {
            throw new IllegalArgumentException("You can only edit your own feedback");
        }
        
        if (fb.getDeletedAt() != null) {
            throw new IllegalArgumentException("Cannot edit deleted feedback");
        }

        if (request.getRating() != null) fb.setRating(request.getRating());
        if (request.getComment() != null) fb.setComment(request.getComment());
        fb.setUpdated(LocalDateTime.now());
        fb.setIsApproved(false); // Re-submit for approval

        FeedBack updated = feedBackRepository.save(fb);
        return FeedbackMapper.toDto(updated);
    }

    @Override
    @Transactional
    public void deleteFeedback(String feedbackId) {
        UUID id = UUID.fromString(feedbackId);
        UUID currentUserId = SecurityUtils.currentUserId();
        
        FeedBack fb = feedBackRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Feedback not found"));
        
        if (!fb.getUser().getId().equals(currentUserId)) {
            throw new IllegalArgumentException("You can only delete your own feedback");
        }

        fb.setDeletedAt(LocalDateTime.now());
        fb.setStatus(Status.INACTIVE);
        feedBackRepository.save(fb);
    }

    @Override
    public List<FeedbackResponseDTO> getFeedbacksByToy(String toyId) {
        UUID id = UUID.fromString(toyId);
        UUID currentUserId = null;
        
        try {
            currentUserId = SecurityUtils.currentUserId();
        } catch (Exception e) {
            // Anonymous user
        }
        
        List<FeedBack> list = feedBackRepository.findByToysIdAndStatusAndIsApprovedAndDeletedAtIsNullWithUser(
                id, Status.ACTIVE, true);
        
        UUID finalCurrentUserId = currentUserId;
        return list.stream()
                .map(fb -> {
                    boolean isLiked = finalCurrentUserId != null && 
                            feedbackLikeRepository.existsByFeedbackIdAndUserId(fb.getId(), finalCurrentUserId);
                    return FeedbackMapper.toDto(fb, isLiked);
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<FeedbackResponseDTO> getMyFeedbacks() {
        UUID currentUserId = SecurityUtils.currentUserId();
        List<FeedBack> list = feedBackRepository.findByUserIdAndDeletedAtIsNull(currentUserId);
        return list.stream().map(FeedbackMapper::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void likeFeedback(String feedbackId) {
        UUID id = UUID.fromString(feedbackId);
        UUID currentUserId = SecurityUtils.currentUserId();
        
        FeedBack fb = feedBackRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Feedback not found"));
        
        if (feedbackLikeRepository.existsByFeedbackIdAndUserId(id, currentUserId)) {
            throw new IllegalArgumentException("You already liked this feedback");
        }

        FeedbackLike like = FeedbackLike.builder()
                .feedback(fb)
                .user(SecurityUtils.currentUser())
                .createdAt(LocalDateTime.now())
                .build();
        
        feedbackLikeRepository.save(like);
        
        fb.setLikeCount(fb.getLikeCount() + 1);
        feedBackRepository.save(fb);
    }

    @Override
    @Transactional
    public void unlikeFeedback(String feedbackId) {
        UUID id = UUID.fromString(feedbackId);
        UUID currentUserId = SecurityUtils.currentUserId();
        
        FeedBack fb = feedBackRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Feedback not found"));
        
        if (!feedbackLikeRepository.existsByFeedbackIdAndUserId(id, currentUserId)) {
            throw new IllegalArgumentException("You haven't liked this feedback");
        }

        feedbackLikeRepository.deleteByFeedbackIdAndUserId(id, currentUserId);
        
        fb.setLikeCount(Math.max(0, fb.getLikeCount() - 1));
        feedBackRepository.save(fb);
    }

    @Override
    @Transactional
    public void reportFeedback(String feedbackId, FeedbackReportRequestDTO request) {
        UUID id = UUID.fromString(feedbackId);
        UUID currentUserId = SecurityUtils.currentUserId();
        
        FeedBack fb = feedBackRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Feedback not found"));
        
        if (feedbackReportRepository.existsByFeedbackIdAndUserId(id, currentUserId)) {
            throw new IllegalArgumentException("You already reported this feedback");
        }

        FeedbackReport report = FeedbackReport.builder()
                .feedback(fb)
                .user(SecurityUtils.currentUser())
                .reason(request.getReason())
                .createdAt(LocalDateTime.now())
                .resolved(false)
                .build();
        
        feedbackReportRepository.save(report);
        
        fb.setReportCount(fb.getReportCount() + 1);
        feedBackRepository.save(fb);
    }

    // ================= SELLER APIs =================

    @Override
    @Transactional
    public FeedbackResponseDTO replyToFeedback(String feedbackId, FeedbackReplyRequestDTO request) {
        UUID id = UUID.fromString(feedbackId);
        
        FeedBack fb = feedBackRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Feedback not found"));
        
        fb.setSellerReply(request.getReply());
        fb.setSellerReplyAt(LocalDateTime.now());
        
        FeedBack updated = feedBackRepository.save(fb);
        return FeedbackMapper.toDto(updated);
    }

    // ================= ADMIN APIs =================

    @Override
    public List<FeedbackResponseDTO> getPendingFeedbacks() {
        List<FeedBack> list = feedBackRepository.findByIsApprovedAndDeletedAtIsNullWithUser(false);
        return list.stream().map(FeedbackMapper::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public FeedbackResponseDTO approveFeedback(String feedbackId) {
        UUID id = UUID.fromString(feedbackId);
        FeedBack fb = feedBackRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Feedback not found"));
        
        fb.setIsApproved(true);
        fb.setStatus(Status.ACTIVE);
        
        FeedBack updated = feedBackRepository.save(fb);
        return FeedbackMapper.toDto(updated);
    }

    @Override
    @Transactional
    public FeedbackResponseDTO rejectFeedback(String feedbackId) {
        UUID id = UUID.fromString(feedbackId);
        FeedBack fb = feedBackRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Feedback not found"));
        
        fb.setIsApproved(false);
        fb.setStatus(Status.INACTIVE);
        
        FeedBack updated = feedBackRepository.save(fb);
        return FeedbackMapper.toDto(updated);
    }

    @Override
    @Transactional
    public FeedbackResponseDTO hideFeedback(String feedbackId) {
        UUID id = UUID.fromString(feedbackId);
        FeedBack fb = feedBackRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Feedback not found"));
        
        fb.setStatus(Status.INACTIVE);
        
        FeedBack updated = feedBackRepository.save(fb);
        return FeedbackMapper.toDto(updated);
    }

    @Override
    public List<FeedbackResponseDTO> getAllFeedbacks() {
        return feedBackRepository.findAllByDeletedAtIsNullWithUser().stream()
                .map(FeedbackMapper::toDto)
                .collect(Collectors.toList());
    }
}
