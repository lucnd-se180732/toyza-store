package com.toyza.repository;

import com.toyza.entity.FeedbackReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface FeedbackReportRepository extends JpaRepository<FeedbackReport, UUID> {
    boolean existsByFeedbackIdAndUserId(UUID feedbackId, UUID userId);
    List<FeedbackReport> findByFeedbackId(UUID feedbackId);
    List<FeedbackReport> findByResolved(Boolean resolved);
}
