package com.toyza.controller;

import com.toyza.dto.request.BannerRequest;
import com.toyza.dto.response.BannerResponse;
import com.toyza.service.interfaces.BannerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/admin/banners")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminBannerController {

    private final BannerService bannerService;

    @GetMapping
    public List<BannerResponse> getAll() {
        return bannerService.getAllBanners();
    }

    @PostMapping
    public BannerResponse create(
            @RequestBody @Valid BannerRequest request
    ) {
        return bannerService.createBanner(request);
    }

    @PutMapping("/{id}")
    public BannerResponse update(
            @PathVariable UUID id,
            @RequestBody @Valid BannerRequest request
    ) {
        return bannerService.updateBanner(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        bannerService.deleteBanner(id);
    }
}
