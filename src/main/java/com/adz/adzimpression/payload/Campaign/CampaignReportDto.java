package com.adz.adzimpression.payload.Campaign;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
public class CampaignReportDto implements Serializable {

    private Date date;
    private String name;
    private String status;
    private Object totalBudget;
    private Object price;
    private Object campaignType;
    private Object targetCpc;
    private Object actualPrice;
    private Object totalClicks;
    private Object totalResponse;
    private Object impressionsWon;
    private Object winRate;
    private Long campaignId;
    private Double totalSpend;
    private Object activateTime;
    private Object expireTime;
    private Object createdUserId;
    private Object budgetType;
 	private Integer billingStatus;
}
