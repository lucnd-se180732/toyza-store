package com.toyza.controller;

import com.toyza.dto.Response.PromotionResponse;
import com.toyza.service.interfaces.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/public/promotions")
@RequiredArgsConstructor
public class PublicPromotionController {

    private final PromotionService promotionService;

    // GET ACTIVE PROMOTIONS
    @GetMapping("/active")
    public List<PromotionResponse> getActivePromotions() {
        return promotionService.getActivePromotions();
    }
}
