package com.toyza.controller;

import com.toyza.dto.response.PromotionResponse;
import com.toyza.service.interfaces.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("promotions")
@RequiredArgsConstructor
public class PublicPromotionController {

    private final PromotionService promotionService;

    // GET ACTIVE PROMOTIONS
    @GetMapping("/active")
    public List<PromotionResponse> getActivePromotions() {
        return promotionService.getActivePromotions();
    }
}
