package com.adz.adzimpression.payload.dayofweek;

import com.adz.adzimpression.payload.dashboard.AdData;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DayOfWeekCampaignBasedResponse {

    private Long campaignId;
    private String campaignName;
    private String dayName;
    private Integer dayOrder;
    private Double totalSpend;
    private Long totalClicks;
    private Long totalConversion;
    private Long totalImpressions;
    private BigDecimal totalCtr;
    private List<DayOfWeekAdsBasedResponse> adsData;


    public DayOfWeekCampaignBasedResponse(
            Long campaignId,
            String campaignName,
            String dayName,
            Integer dayOrder,
            Double totalSpend,
            Long totalClicks,
            Long totalConversion,
            Long totalImpressions,
            BigDecimal totalCtr

    ) {

        this.campaignId = campaignId ;
        this.campaignName = campaignName;
        this.dayName = dayName;
        this.dayOrder = dayOrder;
        this.totalSpend = totalSpend;
        this.totalClicks = totalClicks;
        this.totalConversion = totalConversion;
        this.totalImpressions = totalImpressions;
        this.totalCtr = totalCtr;


    }
}