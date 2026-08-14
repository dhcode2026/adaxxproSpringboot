package com.adz.adzimpression.payload.impressionctr;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ImpressionCtrCampaign {
    private Long campaignId;
    private String campaignName;
    private Long totalWin;
    private Long clicks;
    private Double totalCtr;
    private List<ImpressionCtrAd> adsData;
}
