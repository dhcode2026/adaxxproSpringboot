package com.adz.adzimpression.service.campaign;

import lombok.Data;

import java.util.List;


@Data
public class CampaignApiRequest {

    private String startDate;
    private String endDate;
    private List<Integer> campaignId;
}
