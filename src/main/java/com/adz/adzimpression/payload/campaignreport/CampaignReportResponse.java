package com.adz.adzimpression.payload.campaignreport;

import lombok.Data;
import org.springframework.data.domain.Page;

import java.util.List;

@Data
public class CampaignReportResponse {
    private List<CampaignExchangeResponseData> campaignReportResponseData;
}
