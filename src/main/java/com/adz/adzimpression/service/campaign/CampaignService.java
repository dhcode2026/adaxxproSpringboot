package com.adz.adzimpression.service.campaign;

import com.adz.adzimpression.payload.Campaign.*;
import com.adz.adzimpression.payload.Campaign.log.ApiRequestPostBackConversion;
import com.adz.adzimpression.payload.UpdateStatusRequest;
import jakarta.servlet.http.HttpServletRequest;

public interface CampaignService {
    Object getAllCampaign(HttpServletRequest request);

    Object getAllCampaignWithDate(CampaignApiRequest campaignApiRequest,HttpServletRequest request);

    ApiResponseCampaign getCampaignById(Long id,HttpServletRequest request);

    ApiResponseCampaign updateCampaignById(Long id, ApiRequestCampaign apiRequestCampaign,HttpServletRequest request);

    Object updateStatus(UpdateStatusRequest status,HttpServletRequest httpServletRequest);

    Object createCampaign(ApiRequestCampaign apiRequestCampaign,HttpServletRequest request);

    ApiResponseCampaign deleteCampaignById(Long id,HttpServletRequest header);

    Object getPostBackConversion(ApiRequestPostBackConversion apiRequestPostBackConversion, HttpServletRequest httpServletRequest);
}