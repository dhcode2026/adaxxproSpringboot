package com.adz.adzimpression.service.bannersize;

import com.adz.adzimpression.payload.bannersize.ApiRequestBannerSize;
import com.adz.adzimpression.payload.bannersize.ApiResponseBannerSize;
import jakarta.servlet.http.HttpServletRequest;

public interface BannerSizeService {
    ApiResponseBannerSize getAllBannerSize();

    ApiResponseBannerSize createBannerSize(ApiRequestBannerSize apiRequestBannerSize, HttpServletRequest header);
}
