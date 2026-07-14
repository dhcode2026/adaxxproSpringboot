package com.adz.adzimpression.payload.Campaign.log;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.sql.Timestamp;

@Data
@AllArgsConstructor
public class ApiResponseClickLog {


    private Timestamp timestamp;
    private String appName;
    private Integer campaignId;
    private String campaignName;
    private String clickId;
    private String exchangeName;
    private String ip;
    private String publisherId;
    private String userAgent;
    private String eventRevenu;
    private String appsflyerUrl;
    private String externalCampaignId;
    private String externdName;
    private String impId;
    private Integer creativeId;
    private String creativesName;
    private String destinationUrl;
    private String type;
    private String osv;
}
