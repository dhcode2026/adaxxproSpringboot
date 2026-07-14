package com.adz.adzimpression.service.audience;

import com.adz.adzimpression.payload.audience.ApiRequestAudience;
import com.adz.adzimpression.payload.audience.ApiResponseAudience;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Date;

public interface AudienceService {
    ApiResponseAudience getAllAudience();

    ApiResponseAudience createAudience(Long brandId, ApiRequestAudience apiRequestAudience, HttpServletRequest header);

    ApiResponseAudience getAudienceById(Long audienceId);

    ApiResponseAudience updateAudienceById(Long audienceId, ApiRequestAudience apiRequestAudience ,HttpServletRequest header);

    ApiResponseAudience deleteAudienceById(Long audienceId,HttpServletRequest header);
    
    ApiResponseAudience updateStatus(Long audienceId,Integer status,HttpServletRequest header);

    ApiResponseAudience getStatus(Integer status);

    ApiResponseAudience getBYDateRange(Long brandId,String range, Date startDate, Date endDate);

    ApiResponseAudience searchAudience(String name);

    ApiResponseAudience getAudienceByBrandId(Long brandId);

    ApiResponseAudience getStatusNotAchieved();
}
