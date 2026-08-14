package com.adz.adzimpression.payload.impressionctr;

import lombok.*;

import java.util.List;

@Getter
@Setter

@AllArgsConstructor
@NoArgsConstructor
public class ImpressionCtrCountry {
    private String country;
    private Long totalWin;
    private Long clicks;
    private Double totalCtr;
    private List<ImpressionCtrCampaign> campaignData;
}


