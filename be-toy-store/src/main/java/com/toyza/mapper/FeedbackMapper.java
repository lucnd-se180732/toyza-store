package com.toyza.mapper;

import com.toyza.dto.response.FeedbackResponseDTO;
import com.toyza.entity.FeedBack;

public final class FeedbackMapper {
    private FeedbackMapper() {}

    public static FeedbackResponseDTO toDto(FeedBack fb) {
        return toDto(fb, false);
    }

    public static FeedbackResponseDTO toDto(FeedBack fb, Boolean isLikedByCurrentUser) {
        if (fb == null) return null;
        FeedbackResponseDTO dto = new FeedbackResponseDTO();
        dto.setId(fb.getId());
        dto.setRating(fb.getRating());
        dto.setComment(fb.getComment());
        dto.setStatus(fb.getStatus());
        dto.setCreated(fb.getCreated());
        dto.setUpdated(fb.getUpdated());
        dto.setLikeCount(fb.getLikeCount());
        dto.setReportCount(fb.getReportCount());
        dto.setIsApproved(fb.getIsApproved());
        dto.setIsLikedByCurrentUser(isLikedByCurrentUser);
        dto.setSellerReply(fb.getSellerReply());
        dto.setSellerReplyAt(fb.getSellerReplyAt());
        if (fb.getUser() != null) dto.setUsername(fb.getUser().getEmail());
        return dto;
    }
}
