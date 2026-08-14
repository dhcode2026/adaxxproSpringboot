package com.adz.adzimpression.service.campaignreport;

import com.adz.adzimpression.payload.Campaign.ApiRequestCampaign;
import com.adz.adzimpression.payload.campaignreport.ApiRequestCampaignReport;
import com.adz.adzimpression.payload.campaignreport.CampaignReportResponse;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface CampaignReportService {

    List<CampaignReportResponse> campaignreport(ApiRequestCampaignReport request , HttpServletRequest header_request,int size,int page);
}
