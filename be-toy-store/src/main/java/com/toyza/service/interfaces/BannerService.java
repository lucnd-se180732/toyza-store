package com.toyza.service.interfaces;

import com.toyza.dto.request.BannerRequest;
import com.toyza.dto.response.BannerResponse;
import com.toyza.dto.response.PublicBannerResponse;
import com.toyza.enums.BannerPosition;

import java.util.List;
import java.util.UUID;

public interface BannerService {


    List<BannerResponse> getActiveBanners(BannerPosition position);


    BannerResponse createBanner(BannerRequest request);

    BannerResponse updateBanner(UUID id, BannerRequest request);

    void deleteBanner(UUID id);

    List<BannerResponse> getAllBanners();

    List<PublicBannerResponse> getPublicBanners(BannerPosition position);
}