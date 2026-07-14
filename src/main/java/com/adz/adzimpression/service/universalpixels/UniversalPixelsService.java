package com.adz.adzimpression.service.universalpixels;

import com.adz.adzimpression.payload.universalpixels.ApiRequestUniversalPixels;
import com.adz.adzimpression.payload.universalpixels.ApiResponseUniversalPixels;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Date;

public interface UniversalPixelsService {
    ApiResponseUniversalPixels getAllUniversalPixels();

    ApiResponseUniversalPixels createUniversalPixels(Long barndId,ApiRequestUniversalPixels apiRequestUniversalPixels, HttpServletRequest header);

    ApiResponseUniversalPixels getUniversalPixelsById(Long universalPixelsId);

    ApiResponseUniversalPixels updateUniversalPixelsById(Long universalPixelsId, ApiRequestUniversalPixels apiRequestUniversalPixels, HttpServletRequest header);

    ApiResponseUniversalPixels deleteUniversalPixelsById(Long universalPixelsId, HttpServletRequest header);

    ApiResponseUniversalPixels getStatus(Long universalPixelsId);

    ApiResponseUniversalPixels updateStatus(Long universalPixelsId,Integer status, HttpServletRequest header);

    ApiResponseUniversalPixels getBYDateRange(Long brandId,String range, Date startDate, Date endDate);

    ApiResponseUniversalPixels getUniversalPixelsByBrandId(Long brandId);

    ApiResponseUniversalPixels getStatusNotAchieved();
}
