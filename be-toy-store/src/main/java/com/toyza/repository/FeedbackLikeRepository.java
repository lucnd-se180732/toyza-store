package com.toyza.repository;

import com.toyza.entity.FeedbackLike;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FeedbackLikeRepository extends JpaRepository<FeedbackLike, UUID> {
    boolean existsByFeedbackIdAndUserId(UUID feedbackId, UUID userId);
    Optional<FeedbackLike> findByFeedbackIdAndUserId(UUID feedbackId, UUID userId);
    void deleteByFeedbackIdAndUserId(UUID feedbackId, UUID userId);
}
