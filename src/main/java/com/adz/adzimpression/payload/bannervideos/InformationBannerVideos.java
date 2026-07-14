package com.adz.adzimpression.payload.bannervideos;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationBannerVideos implements Serializable {
    private Long id;
    private String customerId;
    private String subId;
    private String type;
    private Long campaignId;
    private Long creativesId;
    private LocalDateTime intervalStart;
    private LocalDateTime intervalEnd;
    private BigDecimal totalBudget;
    private Integer vastVideoWidth;
    private Integer vastVideoHeight;
    private Integer vastVideoLinearity;
    private BigDecimal bidEcpm;
    private String cur;
    private Integer vastVideoDuration;
    private String vastVideoType;
    private Integer vastVideoProtocol;
    private Integer bids;
    private Integer clicks;
    private Integer pixels;
    private Integer wins;
    private BigDecimal totalCost;
    private BigDecimal dailyCost;
    private BigDecimal dailyBudget;
    private String frequencySpec;
    private String frequencyExpire;
    private String frequencyCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private BigDecimal hourlyBudget;
    private String name;
    private Integer targetId;
    private BigDecimal hourlyCost;
    private Integer vastVideoBitrate;
    private String mimeType;
    private String deals;
    private String widthRange;
    private String heightRange;
    private String widthHeightList;
    private List<Integer> rules;
    private Integer interstitial;
    private String extSpec;
    private List<Integer> attr;
    private String video;
    private String destinationUrl;
    private String impressionTrackingUrl;
    private String brandName;
    private String videoUrl;
    private String videoUpload;
    private String contenttype;
    private String position;
    private String vastXml;
    private String status;
    private List<String> brandCategory;
}
