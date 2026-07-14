package com.adz.adzimpression.payload.kibanaformula;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class SummaryHourlyDTO {


    private Long campaignId;
    private String campaignName;
    private Double campaignBudget;

    private String campaignStartDate;
    private String campaignEndDate;
    private String campaignStatus;
    private Double campaignCpmBid;

    private Double totalRequest;
    private Double totalResponse;
    private Double totalCtr;
    private Double totalEpc;
    private Double totalImpressionsWon;
    private Double totalPlatformMargin;
    private Double totalClicks;
    private Double totalCost;
    private Double totalRevenue;
    private Double totalSpend;
    private Double totalWinPercentage;
    private Double mediaSpend;
    private Double totalWin;
    private Double platformEcpm;
    private Double mediaEcpm;
    private Double platformSpend;
    private Double ecpm;
    private Double groupPercentage;
    private String reportDate;
    private String hourBucket;


}
