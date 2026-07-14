package com.adz.adzimpression.payload.bannerimage;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestBannerImage {

    private String customerId;
    private Long campaignId;
    private Long creativesId;
    private String subId;
    private String type;
    private LocalDateTime intervalStart;
    private LocalDateTime intervalEnd;
    private BigDecimal totalBudget;
    private List<String> brandCategory;
    private Integer width;
    private Integer height;
    private BigDecimal bidEcpm;
    private String cur;
    private BigDecimal totalCost;
    private String contenttype;
    private String imageUrl;
    private String htmltemplate;
    private Integer bids;
    private Integer clicks;
    private Integer pixels;
    private Integer wins;
    private BigDecimal dailyBudget;
    private BigDecimal hourlyBudget;
    private BigDecimal dailyCost;
    private Integer targetId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String name;
    private String frequencySpec;
    private String frequencyExpire;
    private String frequencyCount;
    private BigDecimal hourlyCost;
    private String deals;
    private String widthRange;
    private String heightRange;
    private String widthHeightList;
    private List<Integer> rules;
    private String position;
    private Integer interstitial;
    private String extSpec;
    private List<Integer> attr;
    private String image;
    private String bannerSize;
    private String impressionTrackingUrl;
    private String brandName;
    private String imageUpload;
    private String destinationUrl;
    private String status;
}
