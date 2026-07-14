package com.adz.adzimpression.payload.dashboard;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExchangeNameBasedResponse {

    private String exchangeName;
    private Long totalImpressions;
    private Long totalClicks;
    private Double totalSpend;
    private Long totalConversion;
    private BigDecimal totalCtr;

    private List<CampaignData> campaignData;
    public ExchangeNameBasedResponse(String exchangeName, Long totalImpressions, Long totalClicks, Double totalSpend, Long totalConversion, BigDecimal totalCtr) {
        this.exchangeName = exchangeName;
        this.totalImpressions = totalImpressions;
        this.totalClicks = totalClicks;
        this.totalSpend = totalSpend;
        this.totalConversion = totalConversion;
        this.totalCtr = totalCtr;
    }
}