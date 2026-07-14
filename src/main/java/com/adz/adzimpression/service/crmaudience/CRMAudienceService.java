package com.adz.adzimpression.service.crmaudience;

import com.adz.adzimpression.payload.crmaudience.ApiRequestCRMAudience;
import com.adz.adzimpression.payload.crmaudience.ApiResponseCRMAudience;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Date;

public interface CRMAudienceService {
    ApiResponseCRMAudience createCRMAudience(Long brandId,ApiRequestCRMAudience apiRequestCRMAudience,HttpServletRequest header);

    ApiResponseCRMAudience getCRMAudience();

    ApiResponseCRMAudience getCRMAudienceById(long CRMAudienceId);

    ApiResponseCRMAudience updateCRMAudienceById(Long CRMAudienceId, ApiRequestCRMAudience apiRequestCRMAudience, HttpServletRequest header);

    ApiResponseCRMAudience deleteCRMAudienceById(Long CRMAudienceId,HttpServletRequest header);

    ApiResponseCRMAudience getBYDateRange(Long brandId,String range,Date startDate, Date endDate);

    ApiResponseCRMAudience updateStatus(Long crmAudienceId, Integer status,HttpServletRequest header);

    ApiResponseCRMAudience searchCRMAudience(String name);

    ApiResponseCRMAudience getCRMAudienceByBrandId(Long brandId);

    ApiResponseCRMAudience getStatusNotAchieved();

    ApiResponseCRMAudience getStatus(Integer status);
}
