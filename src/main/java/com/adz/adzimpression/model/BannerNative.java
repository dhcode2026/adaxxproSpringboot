package com.adz.adzimpression.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.boot.Banner;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "banner_natives")
public class BannerNative  implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
    @CreationTimestamp
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String name;
    private BigDecimal hourlyCost;
    private String deals;
    private List<String> brandCategory;
    private List<Integer> rules;
    private Integer interstitial;
    private String widthRange;
    private String heightRange;
    private String widthHeightList;
    private String nativeAssets;
    private String nativeLink;
    private String nativeTrkUrls;
    @Column(columnDefinition = "text")
    private String nativeJsTracker;
    private Integer nativeContext;
    private Integer nativeContextsubtyp;
    private Integer nativePlcmttype;
    private Integer nativePlcmtct;
    private String extSpec;
    @Column(name = "attr", columnDefinition = "integer[]")
    private List<Integer> attr;
    @Column(columnDefinition = "TEXT")
    private String image;
    private String imageUrl;
    @Column(columnDefinition = "text")
    private String destinationUrl;
    @Column(columnDefinition = "text")
    private String impressionTrackingUrl;
    private String brandDomain;
    private String body;
    private String headLine;
    private String brand;
    private String ctaText;
    private String sponsoredLabel;
    private String mediaType;
    private String video;
    @Column(columnDefinition = "TEXT")
    private String iconLogo;
    private String contenttype;
    private String iconType;
    private String position;
    private String link;
    private String status;
   private Integer creativeAttributes;
    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "brand_id")
    private Brand brandId;

    public BannerNative(String customerId, String subId, String type, Long campaignId, Long creativesId, LocalDateTime intervalStart, LocalDateTime intervalEnd, BigDecimal totalBudget, BigDecimal bidEcpm, String cur, BigDecimal totalCost, String htmltemplate, Integer bids, Integer clicks, Integer pixels, Integer wins, BigDecimal dailyBudget, BigDecimal hourlyBudget, BigDecimal dailyCost, LocalDateTime createdAt, LocalDateTime updatedAt, String name, BigDecimal hourlyCost, String deals, List<Integer> rules, Integer interstitial, String widthRange, String heightRange, String widthHeightList, String nativeAssets, String nativeLink, String nativeTrkUrls, String nativeJsTracker, Integer nativeContext, Integer nativeContextsubtyp, Integer nativePlcmttype, Integer nativePlcmtct, String extSpec, List<Integer> attr, String image, String imageUrl, String destinationUrl, String impressionTrackingUrl, String brandDomain, String body, String headLine, String brand, String ctaText, String sponsoredLabel, String mediaType, String video, String iconLogo, String contenttype, String iconType, String position, String link, String status, Brand brandId,List<String> brandCategory, Integer creativeAttributes) {
        this.customerId = customerId;
        this.subId = subId;
        this.type = type;
        this.campaignId = campaignId;
        this.creativesId = creativesId;
        this.intervalStart = intervalStart;
        this.intervalEnd = intervalEnd;
        this.totalBudget = totalBudget;
        this.bidEcpm = bidEcpm;
        this.cur = cur;
        this.totalCost = totalCost;
        this.htmltemplate = htmltemplate;
        this.bids = bids;
        this.clicks = clicks;
        this.pixels = pixels;
        this.wins = wins;
        this.dailyBudget = dailyBudget;
        this.hourlyBudget = hourlyBudget;
        this.dailyCost = dailyCost;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.name = name;
        this.hourlyCost = hourlyCost;
        this.deals = deals;
        this.rules = rules;
        this.interstitial = interstitial;
        this.widthRange = widthRange;
        this.heightRange = heightRange;
        this.widthHeightList = widthHeightList;
        this.nativeAssets = nativeAssets;
        this.nativeLink = nativeLink;
        this.nativeTrkUrls = nativeTrkUrls;
        this.nativeJsTracker = nativeJsTracker;
        this.nativeContext = nativeContext;
        this.nativeContextsubtyp = nativeContextsubtyp;
        this.nativePlcmttype = nativePlcmttype;
        this.nativePlcmtct = nativePlcmtct;
        this.extSpec = extSpec;
        this.attr = attr;
        this.image = image;
        this.imageUrl = imageUrl;
        this.destinationUrl = destinationUrl;
        this.impressionTrackingUrl = impressionTrackingUrl;
        this.brandDomain = brandDomain;
        this.body = body;
        this.headLine = headLine;
        this.brand = brand;
        this.ctaText = ctaText;
        this.sponsoredLabel = sponsoredLabel;
        this.mediaType = mediaType;
        this.video = video;
        this.iconLogo = iconLogo;
        this.contenttype = contenttype;
        this.iconType = iconType;
        this.position = position;
        this.link = link;
        this.status = status;
        this.brandId = brandId;
        this.brandCategory = brandCategory;
        this.creativeAttributes=creativeAttributes;
    }
}