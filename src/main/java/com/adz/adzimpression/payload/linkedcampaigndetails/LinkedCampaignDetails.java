package com.adz.adzimpression.payload.linkedcampaigndetails;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LinkedCampaignDetails {

    private Long campaignId;
    private String linkedCampaignName;
    private String CampaignGroup;
    private String flightStartdate;
    private String flightEnddate;
}
