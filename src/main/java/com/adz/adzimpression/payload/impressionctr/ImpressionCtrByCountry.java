package com.adz.adzimpression.payload.impressionctr;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ImpressionCtrByCountry {


    private String country;
    private String campaignName;
    private String exchange;
    private Long totalImpressions;
    private Long totalClicks;
    private Long totalConversion;

    private BigDecimal totalCtr;

    public ImpressionCtrByCountry(
                               String country,
                               String campaignName,
                               String exchange,
                               Long totalImpressions,
                               Long totalClicks,
                               Long totalConversion,
                               BigDecimal totalCtr) {

        this.country = country;
        this.campaignName = campaignName;
        this.exchange = exchange;
        this.totalImpressions = totalImpressions;
        this.totalClicks = totalClicks;
        this.totalConversion = totalConversion;
        this.totalCtr = totalCtr;
    }
}