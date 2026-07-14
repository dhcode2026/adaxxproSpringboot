package com.adz.adzimpression.payload.kibanaformula;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationKibanaFormulaArchived implements Serializable {

    private Long campaignId;
    private Integer totalClicks;
    private Integer totalRequest;
    private Integer conversion;
    private Integer totalCost;
    private Integer totalWin;
    private Integer totalResponse;
    private Double ctr;
    private Double cvr;
    private Double winPercentage;
    private Double impressionsWon;
    private BigDecimal totalRevenue;
    private Double ecpm;
    private Double mediaSpend;
    private BigDecimal epc;
    private BigDecimal totalRpm;
    private BigDecimal roas;
    private BigDecimal revenuePerConversion;
    private Integer totalEcpc;
    private Integer totalEcpa;
    private Double completionRate;
    private Integer startCount;
    private Integer percent25;
    private Integer percent50;
    private Integer completeCount;
    private Integer percent75;
    private Double bidPublisher;
    private Double platformFee;
    private Double platformMargin;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
