package com.toyza.service.interfaces;



import com.toyza.dto.Request.PromotionRequest;
import com.toyza.dto.Response.PromotionResponse;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface PromotionService {

    PromotionResponse create(PromotionRequest request);

    PromotionResponse update(UUID id, PromotionRequest request);

    void delete(UUID id);

    PromotionResponse getById(UUID id);

    List<PromotionResponse> getAll();

    List<PromotionResponse> getActivePromotions();

    void setEnabled(UUID id, boolean enabled);
}

