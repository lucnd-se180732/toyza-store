package com.toyza.service.impl;

import com.toyza.dto.Request.BannerRequest;
import com.toyza.dto.Response.BannerResponse;
import com.toyza.dto.Response.PublicBannerResponse;
import com.toyza.entity.Banner;
import com.toyza.enums.BannerPosition;
import com.toyza.exception.ResourceNotFoundException;
import com.toyza.repository.BannerRepository;
import com.toyza.service.interfaces.BannerService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class BannerServiceImpl implements BannerService {

    private final BannerRepository bannerRepository;

    @Override
    @Transactional(readOnly = true)
    public List<BannerResponse> getActiveBanners(BannerPosition position) {

        return bannerRepository
                .findActiveBannersByPosition(position)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public BannerResponse createBanner(BannerRequest request) {

        Banner banner = Banner.builder()
                .imageUrl(request.getImageUrl())
                .redirectUrl(request.getRedirectUrl())
                .position(request.getPosition()) // enum
                .priority(request.getPriority())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .active(request.getActive())
                .build();

        return mapToResponse(bannerRepository.save(banner));
    }

    @Override
    public BannerResponse updateBanner(UUID id, BannerRequest request) {

        Banner banner = bannerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Banner not found"));

        banner.setImageUrl(request.getImageUrl());
        banner.setRedirectUrl(request.getRedirectUrl());
        banner.setPosition(request.getPosition()); // enum
        banner.setPriority(request.getPriority());
        banner.setStartTime(request.getStartTime());
        banner.setEndTime(request.getEndTime());
        banner.setActive(request.getActive());

        return mapToResponse(bannerRepository.save(banner));
    }

    @Override
    public void deleteBanner(UUID id) {

        Banner banner = bannerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Banner not found"));

        banner.setActive(false);
        bannerRepository.save(banner);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BannerResponse> getAllBanners() {

        return bannerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private BannerResponse mapToResponse(Banner banner) {

        return BannerResponse.builder()
                .id(banner.getId())
                .imageUrl(banner.getImageUrl())
                .redirectUrl(banner.getRedirectUrl())
                .position(banner.getPosition())
                .priority(banner.getPriority())
                .active(banner.getActive())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PublicBannerResponse> getPublicBanners(BannerPosition position) {

        return bannerRepository
                .findActiveBannersByPosition(position)
                .stream()
                .map(banner -> PublicBannerResponse.builder()
                        .imageUrl(banner.getImageUrl())
                        .redirectUrl(banner.getRedirectUrl())
                        .priority(banner.getPriority())
                        .build())
                .toList();
    }
}
