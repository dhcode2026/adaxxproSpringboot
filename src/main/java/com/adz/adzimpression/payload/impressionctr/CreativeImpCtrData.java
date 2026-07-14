package com.adz.adzimpression.payload.impressionctr;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreativeImpCtrData {
    private String exchange;
    private String country;
    private Long campaignId;
    private String campaignName;
    private Long creativeId;
    private Long totalImpressions;
    private Long totalClicks;
    private Long totalConversion;
    private BigDecimal totalCtr;

    public CreativeImpCtrData(String exchange, String country,
                              Number campaignId, String campaignName, Number creativeId,
                              Number totalImpressions, Number totalClicks, Number totalConversion,
                              Number totalCtr) {

        this.exchange = exchange;
        this.country = country;

        this.campaignId = campaignId != null ? campaignId.longValue() : null;
        this.campaignName = campaignName;

        this.creativeId = creativeId != null ? creativeId.longValue() : null;
        this.totalImpressions = totalImpressions != null ? totalImpressions.longValue() : 0L;
        this.totalClicks = totalClicks != null ? totalClicks.longValue() : 0L;
        this.totalConversion = totalConversion != null ? totalConversion.longValue() : 0L;

        this.totalCtr = (totalCtr != null) ? new BigDecimal(totalCtr.toString()) : BigDecimal.ZERO;
    }
}