package com.adz.adzimpression.payload.dashboard;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;


@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CampaignData {

    private Long campaignId;
    private String campaignName;
    private Double totalSpend;
    private Long totalClicks;
    private Long totalConversion;
    private Long totalImpressions;
    private BigDecimal totalCtr;
    private List<AdData> adsData;
    private Date date;


    public CampaignData(
            Date  date,
            Long campaignId,
            String campaignName,
            Double totalSpend,
            Long totalClicks,
            Long totalConversion,
            Long totalImpressions,
            BigDecimal totalCtr

    ) {
        this.date = date;
        this.campaignId = campaignId ;
        this.campaignName = campaignName;
        this.totalSpend = totalSpend;
        this.totalClicks = totalClicks;
        this.totalConversion = totalConversion;
        this.totalImpressions = totalImpressions;
        this.totalCtr = totalCtr;



    }
}
