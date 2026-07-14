package com.adz.adzimpression.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class KibanaFormula implements Serializable {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long campaignId;
    private Integer totalClicks;
    private Integer totalRequest;
    private Integer conversion;
    private Integer totalPixels;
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
    private Double platformEcpm;
    private Double mediaEcpm;
    private Double platformMargin;
    private Double platformSpend;
    private  Double totalSpend;
    private String exchange;

    //@CreationTimestamp
    @Column(updatable = false)
    private ZonedDateTime createdAt;

    //@UpdateTimestamp
    private ZonedDateTime updatedAt;

    //@UpdateTimestamp
    private LocalDate date;

    @OneToOne
    @JsonBackReference
    @JoinColumn(name = "id")
    private Campaign campaign;

    public KibanaFormula(Long campaignId, Integer totalClicks, Integer totalRequest, Integer conversion, Integer totalPixels, Integer totalCost, Integer totalWin, Integer totalResponse, Double ctr, Double cvr, Double winPercentage, Double impressionsWon, BigDecimal totalRevenue, Double ecpm, Double mediaSpend, BigDecimal epc, BigDecimal totalRpm, BigDecimal roas, BigDecimal revenuePerConversion, Integer ecpc, Integer ecpa, Campaign campaign,Double bidPublisher, Double platformFee, Double totalSpend,Double platformMargin,Double platformEcpm,Double mediaEcpm,double platformSpend,String exchange) {

        this.campaignId = campaignId;
        this.totalClicks = totalClicks;
        this.totalRequest = totalRequest;
        this.conversion = conversion;
        this.totalPixels = totalPixels;
        this.totalCost = totalCost;
        this.totalWin = totalWin;
        this.totalResponse = totalResponse;
        this.ctr = ctr;
        this.cvr = cvr;
        this.winPercentage = winPercentage;
        this.impressionsWon = impressionsWon;
        this.totalRevenue = totalRevenue;
        this.ecpm = ecpm;
        this.mediaSpend = mediaSpend;
        this.epc = epc;
        this.totalRpm = totalRpm;
        this.roas = roas;
        this.revenuePerConversion = revenuePerConversion;
        this.totalEcpc = totalEcpc;
        this.totalEcpa = totalEcpa;
        this.completionRate = completionRate;
        this.startCount = startCount;
        this.percent25 = percent25;
        this.percent50 = percent50;
        this.completeCount = completeCount;
        this.percent75 = percent75;
        this.campaign = campaign;
        this.bidPublisher = bidPublisher;
        this.platformFee = platformFee;
        this.totalSpend = totalSpend;
        this.platformMargin = platformMargin;
        this.platformEcpm = platformEcpm;
        this.mediaEcpm = mediaEcpm;
        this.platformSpend=platformSpend;
        this.exchange=exchange;
    }

}
