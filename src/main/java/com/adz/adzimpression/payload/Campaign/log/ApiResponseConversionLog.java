package com.adz.adzimpression.payload.Campaign.log;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.sql.Timestamp;

@Data
@AllArgsConstructor
public class ApiResponseConversionLog {

    private Timestamp clickTime;
    private String eventType;
    private Integer campaignId;
    private String eventRevenu;

    private String campaignName;
    private String appName;
    private String clickId;
    private String ip;
    private String externalCampaignId;
    private String impId;

    private Integer creativeId;
    private String creativeName;
    private String creativeType;

    private String appId;
    private String osVersion;
}
