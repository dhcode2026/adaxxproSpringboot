package com.adz.adzimpression.service.bannervideos;

import com.adz.adzimpression.payload.bannervideos.ApiRequestBannerVideos;
import com.adz.adzimpression.payload.bannervideos.ApiResponseBannerVideos;
import jakarta.servlet.http.HttpServletRequest;

public interface BannerVideosService {
    ApiResponseBannerVideos getAllBannerVideos();

    ApiResponseBannerVideos updateBannerVideosById(Long id, ApiRequestBannerVideos apiRequestBannerVideos, HttpServletRequest header);

    ApiResponseBannerVideos getBannerVideosById(Long id);
}
