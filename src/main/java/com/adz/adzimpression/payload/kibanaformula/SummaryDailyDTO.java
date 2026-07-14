package com.adz.adzimpression.payload.kibanaformula;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SummaryDailyDTO {
    private Long brandId;
    private String brandName;
    private Integer brandStatus;

    private Long groupId;
    private String groupName;
    private Double groupBudget;

    private String startDate;
    private String endDate;

    private Integer groupStatus;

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
    private Double percent25;
    private Double percent100;
    private Double percent50;
    private Double percent75;
    private Double AudioVideostarts;
    private String reportDate;
    private String mmpToken;

}
