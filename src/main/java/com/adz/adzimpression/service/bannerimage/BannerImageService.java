package com.adz.adzimpression.service.bannerimage;

import com.adz.adzimpression.payload.bannerimage.ApiRequestBannerImage;
import com.adz.adzimpression.payload.bannerimage.ApiResponseBannerImage;
import com.adz.adzimpression.payload.banners.ApiResponseBanners;
import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDate;

public interface BannerImageService {
    ApiResponseBannerImage getAllBannerImage();

    ApiResponseBanners getAllBanners(Long brandId);

    ApiResponseBannerImage updateBannerImage(Long id, ApiRequestBannerImage apiRequestBannerImage, HttpServletRequest header);

    ApiResponseBannerImage getBannerImageById(Long id);

    ApiResponseBanners getFilter(String status, String type, LocalDate minCreatedDate, LocalDate maxCreatedDate);
}
