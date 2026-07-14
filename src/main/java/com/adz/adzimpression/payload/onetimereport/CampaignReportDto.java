package com.adz.adzimpression.payload.onetimereport;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CampaignReportDto {

    @JsonProperty("date")
    private LocalDate date;

    @JsonProperty("name")
    private String name;

    @JsonProperty("status")
    private String status;

    @JsonProperty("totalBudget")
    private Double totalBudget;

    @JsonProperty("price")
    private Double price;

    @JsonProperty("campaignType")
    private String campaignType;

    @JsonProperty("targetCpc")
    private Double targetCpc;

    @JsonProperty("actualPrice")
    private Double actualPrice;

    @JsonProperty("totalClicks")
    private Integer totalClicks;

    @JsonProperty("totalResponse")
    private Integer totalResponse;

    @JsonProperty("impressionsWon")
    private Double impressionsWon;

    @JsonProperty("winRate")
    private Double winRate;

    @JsonProperty("campaignId")
    private Long campaignId;

    @JsonProperty("totalSpend")
    private Double totalSpend;

    @JsonProperty("activateTime")
    private java.time.LocalDateTime activateTime;

    @JsonProperty("expireTime")
    private java.time.LocalDateTime expireTime;

    @JsonProperty("createdUserId")
    private Long createdUserId;
}

