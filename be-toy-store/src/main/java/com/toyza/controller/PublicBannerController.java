package com.toyza.controller;

import com.toyza.dto.response.PublicBannerResponse;
import com.toyza.enums.BannerPosition;
import com.toyza.service.interfaces.BannerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/banners")
@RequiredArgsConstructor
public class PublicBannerController {

    private final BannerService bannerService;

    @GetMapping
    public List<PublicBannerResponse> getActiveBanners(
            @RequestParam BannerPosition position
    ) {
        return bannerService.getPublicBanners(position);
    }
}
