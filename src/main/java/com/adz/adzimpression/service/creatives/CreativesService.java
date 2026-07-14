package com.adz.adzimpression.service.creatives;

import com.adz.adzimpression.payload.UpdateStatusRequest;
import com.adz.adzimpression.payload.creatives.ApiRequestCreatives;
import com.adz.adzimpression.payload.creatives.ApiResponseCreatives;
import com.adz.adzimpression.payload.linkedcampaigndetails.ApiResponseLinkedCampaignDetails;
import com.adz.adzimpression.payload.linkedcampaigndetails.LinkedCampaignDetails;
import com.adz.adzimpression.payload.linktocampaign.ApiRequestLinkToCampaign;
import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDateTime;
import java.util.List;

public interface CreativesService {
    ApiResponseCreatives getAllCreatives(HttpServletRequest httpServletRequest);

    ApiResponseCreatives createCreatives(ApiRequestCreatives apiRequestCreatives, Long brandId, HttpServletRequest httpServletRequest);

    String linkToCampaign(ApiRequestLinkToCampaign apiRequestLinkToCampaign,HttpServletRequest header);

    ApiResponseCreatives getCreativesById(Long creativesId);

    ApiResponseCreatives updateCreativesById(Long creativesId, ApiRequestCreatives apiRequestCreatives, HttpServletRequest header);

    ApiResponseCreatives getCreativesByBrandId(Long brandId);

    ApiResponseCreatives updateStatus(UpdateStatusRequest request);

    ApiResponseCreatives filterCreatives(String status, String type, LocalDateTime startDate, LocalDateTime endDate,Long brandId);

    ApiResponseLinkedCampaignDetails getLinkedCampaignDetails(Long creativesId);

    String unlinkToCampaign(Long creativesId, List<Long> campaignId,HttpServletRequest header);
}
