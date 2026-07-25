package com.adz.adzimpression.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "banners")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BannerImage implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customerId;
    private Long campaignId;
    private Long creativesId;
    private String subId;
    private String type;
    private LocalDateTime intervalStart;
    private LocalDateTime intervalEnd;
    private BigDecimal totalBudget;
    private Integer width;
    private Integer height;
    private BigDecimal bidEcpm;
    private String cur;
    private BigDecimal totalCost;
    private String contenttype;
    private String imageUrl;
    @Column(columnDefinition = "TEXT")
    private String htmltemplate;
    private Integer bids;
    private Integer clicks;
    private Integer pixels;
    private Integer wins;
    private BigDecimal dailyBudget;
    private BigDecimal hourlyBudget;
    private BigDecimal dailyCost;
    private Integer targetId;
    @CreationTimestamp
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
    @Column(columnDefinition = "text")
    private String image;
    private String bannerSize;
    @Column(columnDefinition = "text")
    private String impressionTrackingUrl;
    private String brandName;
    private String imageUpload;
    @Column(columnDefinition = "text")
    private String destinationUrl;
    private String status;
    private List<String> brandCategory;
     private Integer creativeAttributes;
    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "brand_id")
    private  Brand brand;

    public BannerImage(String customerId, Long campaignId, Long creativesId, String subId, String type, LocalDateTime intervalStart, LocalDateTime intervalEnd, BigDecimal totalBudget, Integer width, Integer height, BigDecimal bidEcpm, String cur, BigDecimal totalCost, String contenttype, String imageUrl, String htmltemplate, Integer bids, Integer clicks, Integer pixels, Integer wins, BigDecimal dailyBudget, BigDecimal hourlyBudget, BigDecimal dailyCost, Integer targetId, LocalDateTime createdAt, LocalDateTime updatedAt, String name, String frequencySpec, String frequencyExpire, String frequencyCount, BigDecimal hourlyCost, String deals, String widthRange, String heightRange, String widthHeightList, List<Integer> rules, String position, Integer interstitial, String extSpec, List<Integer> attr, String image, String bannerSize, String impressionTrackingUrl, String brandName, String imageUpload, String destinationUrl, String status, Brand brand,List<String> brandCategory,Integer creativeAttributes) {
        this.customerId = customerId;
        this.campaignId = campaignId;
        this.creativesId = creativesId;
        this.subId = subId;
        this.type = type;
        this.intervalStart = intervalStart;
        this.intervalEnd = intervalEnd;
        this.totalBudget = totalBudget;
        this.width = width;
        this.height = height;
        this.bidEcpm = bidEcpm;
        this.cur = cur;
        this.totalCost = totalCost;
        this.contenttype = contenttype;
        this.imageUrl = imageUrl;
        this.htmltemplate = htmltemplate;
        this.bids = bids;
        this.clicks = clicks;
        this.pixels = pixels;
        this.wins = wins;
        this.dailyBudget = dailyBudget;
        this.hourlyBudget = hourlyBudget;
        this.dailyCost = dailyCost;
        this.targetId = targetId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.name = name;
        this.frequencySpec = frequencySpec;
        this.frequencyExpire = frequencyExpire;
        this.frequencyCount = frequencyCount;
        this.hourlyCost = hourlyCost;
        this.deals = deals;
        this.widthRange = widthRange;
        this.heightRange = heightRange;
        this.widthHeightList = widthHeightList;
        this.rules = rules;
        this.position = position;
        this.interstitial = interstitial;
        this.extSpec = extSpec;
        this.attr = attr;
        this.image = image;
        this.bannerSize = bannerSize;
        this.impressionTrackingUrl = impressionTrackingUrl;
        this.brandName = brandName;
        this.imageUpload = imageUpload;
        this.destinationUrl = destinationUrl;
        this.status = status;
        this.brand = brand;
        this.brandCategory = brandCategory;
        this.creativeAttributes = creativeAttributes;
    }
}