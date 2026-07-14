package com.adz.adzimpression.payload.banneraudio;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationBannerAudio implements Serializable {


    private Long id;
    private String customerId;
    private String subId;
    private String type;
    private Long campaignId;
    private Long creativesId;
    private LocalDateTime intervalStart;
    private LocalDateTime intervalEnd;
    private BigDecimal totalBudget;
    private BigDecimal bidEcpm;
    private String cur;
    private BigDecimal totalCost;
    private String htmltemplate;
    private Integer bids;
    private Integer clicks;
    private Integer pixels;
    private Integer wins;
    private BigDecimal dailyBudget;
    private BigDecimal hourlyBudget;
    private BigDecimal dailyCost;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String name;
    private BigDecimal hourlyCost;
    private String deals;
    private Integer audioDuration;
    private Integer audioBitrate;
    private Integer audioProtocol;
    private Integer audioApi;
    private List<Integer> rules;
    private Integer interstitial;
    private String widthRange;
    private String heightRange;
    private String widthHeightList;
    private String extSpec;
    private List<Integer> attr;
    private String audio;
    private String audioUrl;
    private String impressionTrackingUrl;
    private String brandName;
    private String destinationUrl;
    private String contenttype;
    private String audioUpload;
    private String position;
    private String status;
    private List<String> brandCategory;
}
