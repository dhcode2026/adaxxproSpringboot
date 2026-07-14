package com.adz.adzimpression.payload.bannernative;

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
public class InformationBannerNative implements Serializable {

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
    private List<Integer> rules;
    private Integer interstitial;
    private String widthRange;
    private String heightRange;
    private String widthHeightList;
    private String nativeAssets;
    private String nativeLink;
    private String nativeTrkUrls;
    private String nativeJsTracker;
    private Integer nativeContext;
    private Integer nativeContextsubtyp;
    private Integer nativePlcmttype;
    private Integer nativePlcmtct;
    private String extSpec;
    private List<Integer> attr;
    private String image;
    private String imageUrl;
    private String destinationUrl;
    private String impressionTrackingUrl;
    private String brandDomain;
    private String body;
    private String headLine;
    private String brand;
    private String ctaText;
    private String sponsoredLabel;
    private String mediaType;
    private String video;
    private String iconLogo;
    private String contenttype;
    private String iconType;
    private String position;
    private String link;
    private String status;
    private List<String> brandCategory;
    private Integer creativeAttributes;
}
