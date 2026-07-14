package com.adz.adzimpression.payload.Campaign;

import com.adz.adzimpression.model.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestCreateCampaign {

    private String impressionType;
    private Boolean deviceId;
    private Boolean userAgent;
    private String pattern;
    private Long mmpId;
    private List<Integer> deals;
    private String learningScope;
    private String pageFold;
    private String osversionOption;
    private String campaignType;
    private Double targetCpc;
    private Double actualPrice;
    private Long agencyId;
    private Long advertiserId;
    private Long userId;
    private Boolean updatestatus;
    private String pacingstatus;
    private String pacingtype;
    private String pacingMode;
    private String externdName;
    private String mmpName;
    private List<Long> linkedAds;
    private Boolean excludeAdsTxt;
    private Boolean targetDirect;
    private Boolean optMade;
    private Boolean optSupply;
    private String flightDate;
    private String flightStartDate;
    private String flightEndDate;
    private Set<CampaignInventory> campaignInventory;
    private Set<CampaignDomain> campaignDomain;
    private Pacing pacing;
    private Set<CampaignGeoLocations> campaignGeoLocations;
    private Set<CampaignLocations> campaignLocations;
    private Set<CampaignConversionEvent> campaignConversionEvents;
    private List<String> blockedCategory;
    private  String blockedAdvertiser;
    private Double bidshadingMultiplier;
    private Double bidMultiplier;
    private String mmpImpressionTrackingUrl;
    private String mmpClickTrackingUrl;
    private List<Long> creativeId;

}
