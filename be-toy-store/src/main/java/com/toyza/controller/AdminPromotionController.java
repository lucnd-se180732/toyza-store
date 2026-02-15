package com.toyza.controller;

import com.toyza.dto.request.PromotionRequest;
import com.toyza.dto.response.PromotionResponse;
import com.toyza.service.interfaces.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/admin/promotions")
@RequiredArgsConstructor
public class AdminPromotionController {

    private final PromotionService promotionService;


    @PostMapping
    @PreAuthorize("hasAuthority('PROMOTION_CREATE')")
    public ResponseEntity<PromotionResponse> createPromotion(
            @Valid @RequestBody PromotionRequest request
    ) {
        PromotionResponse response = promotionService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('PROMOTION_UPDATE')")
    public ResponseEntity<PromotionResponse> updatePromotion(
            @PathVariable UUID id,
            @Valid @RequestBody PromotionRequest request
    ) {
        PromotionResponse response = promotionService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('PROMOTION_DELETE')")
    public ResponseEntity<Void> deletePromotion(
            @PathVariable UUID id
    ) {
        promotionService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    @PreAuthorize("hasAuthority('PROMOTION_LIST')")
    public ResponseEntity<List<PromotionResponse>> getAllPromotions() {
        return ResponseEntity.ok(promotionService.getAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('PROMOTION_READ')")
    public ResponseEntity<PromotionResponse> getPromotionById(
            @PathVariable UUID id
    ) {
        PromotionResponse response = promotionService.getById(id);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/enable")
    @PreAuthorize("hasAuthority('PROMOTION_ACTIVATE')")
    public ResponseEntity<Void> enablePromotion(
            @PathVariable UUID id
    ) {
        promotionService.setEnabled(id, true);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/disable")
    @PreAuthorize("hasAuthority('PROMOTION_DEACTIVATE')")
    public ResponseEntity<Void> disablePromotion(
            @PathVariable UUID id
    ) {
        promotionService.setEnabled(id, false);
        return ResponseEntity.noContent().build();
    }
}
