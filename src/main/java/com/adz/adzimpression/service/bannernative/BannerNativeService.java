package com.adz.adzimpression.service.bannernative;

import com.adz.adzimpression.payload.bannernative.ApiRequestBannerNative;
import com.adz.adzimpression.payload.bannernative.ApiResponseBannerNative;
import jakarta.servlet.http.HttpServletRequest;

public interface BannerNativeService {
    ApiResponseBannerNative getAllBannerNative();

    ApiResponseBannerNative updateBannerNative(Long id, ApiRequestBannerNative apiRequestBannerNative, HttpServletRequest header);

    ApiResponseBannerNative getBannerNativeById(Long id);
}
