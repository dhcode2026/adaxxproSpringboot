package com.adz.adzimpression.payload.dashboard;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;
import software.amazon.awssdk.services.s3.endpoints.internal.Value;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExchangeNameBasedResponse {

    private String exchangeName;
    private Long exchangeUniqueId;
    private Long totalImpressions;
    private Long totalClicks;
    private Double totalSpend;
    private Long totalConversion;
    private BigDecimal totalCtr;

    private List<CampaignData> campaignData;
    public ExchangeNameBasedResponse(String exchangeName, Long exchangeUniqueId, Long totalImpressions, Long totalClicks, Double totalSpend, Long totalConversion, BigDecimal totalCtr) {
        this.exchangeName = exchangeName;
        this.exchangeUniqueId = exchangeUniqueId;
        this.totalImpressions = totalImpressions;
        this.totalClicks = totalClicks;
        this.totalSpend = totalSpend;
        this.totalConversion = totalConversion;
        this.totalCtr = totalCtr;
    }
}