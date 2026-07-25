package com.adz.adzimpression.payload.linkedcampaigndetails;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LinkedCampaignDetails {

    private Long campaignId;
    private String linkedCampaignName;
    private LocalDateTime activeTime;
    private LocalDateTime expireTime;
}
