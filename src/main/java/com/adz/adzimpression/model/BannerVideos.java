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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BannerVideos implements Serializable {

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
    @CreationTimestamp
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private BigDecimal hourlyBudget;
    private List<String> brandCategory;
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
    @Column(columnDefinition = "text")
    private String video;
    @Column(columnDefinition = "text")
    private String destinationUrl;
    @Column(columnDefinition = "text")
    private String impressionTrackingUrl;
    private String brandName;
    private String videoUrl;
    private String videoUpload;
    private String contenttype;
    private String position;
    @Column(length = 32600)
    private String vastXml;
    private String status;
    private Integer creativeAttributes;
    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "brand_id")
    private Brand brand;

    public BannerVideos(String customerId, String subId, String type, Long campaignId, Long creativesId, LocalDateTime intervalStart, LocalDateTime intervalEnd, BigDecimal totalBudget, Integer vastVideoWidth, Integer vastVideoHeight, Integer vastVideoLinearity, BigDecimal bidEcpm, String cur, Integer vastVideoDuration, String vastVideoType, Integer vastVideoProtocol, Integer bids, Integer clicks, Integer pixels, Integer wins, BigDecimal totalCost, BigDecimal dailyCost, BigDecimal dailyBudget, String frequencySpec, String frequencyExpire, String frequencyCount, LocalDateTime createdAt, LocalDateTime updatedAt, BigDecimal hourlyBudget, String name, Integer targetId, BigDecimal hourlyCost, Integer vastVideoBitrate, String mimeType, String deals, String widthRange, String heightRange, String widthHeightList, List<Integer> rules, Integer interstitial, String extSpec, List<Integer> attr, String video, String destinationUrl, String impressionTrackingUrl, String brandName, String videoUrl, String videoUpload, String contenttype, String position, String vastXml, String status, Brand brand,List<String> brandCategory, Integer creativeAttributes) {
        this.customerId = customerId;
        this.subId = subId;
        this.type = type;
        this.campaignId = campaignId;
        this.creativesId = creativesId;
        this.intervalStart = intervalStart;
        this.intervalEnd = intervalEnd;
        this.totalBudget = totalBudget;
        this.vastVideoWidth = vastVideoWidth;
        this.vastVideoHeight = vastVideoHeight;
        this.vastVideoLinearity = vastVideoLinearity;
        this.bidEcpm = bidEcpm;
        this.cur = cur;
        this.vastVideoDuration = vastVideoDuration;
        this.vastVideoType = vastVideoType;
        this.vastVideoProtocol = vastVideoProtocol;
        this.bids = bids;
        this.clicks = clicks;
        this.pixels = pixels;
        this.wins = wins;
        this.totalCost = totalCost;
        this.dailyCost = dailyCost;
        this.dailyBudget = dailyBudget;
        this.frequencySpec = frequencySpec;
        this.frequencyExpire = frequencyExpire;
        this.frequencyCount = frequencyCount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.hourlyBudget = hourlyBudget;
        this.name = name;
        this.targetId = targetId;
        this.hourlyCost = hourlyCost;
        this.vastVideoBitrate = vastVideoBitrate;
        this.mimeType = mimeType;
        this.deals = deals;
        this.widthRange = widthRange;
        this.heightRange = heightRange;
        this.widthHeightList = widthHeightList;
        this.rules = rules;
        this.interstitial = interstitial;
        this.extSpec = extSpec;
        this.attr = attr;
        this.video = video;
        this.destinationUrl = destinationUrl;
        this.impressionTrackingUrl = impressionTrackingUrl;
        this.brandName = brandName;
        this.videoUrl = videoUrl;
        this.videoUpload = videoUpload;
        this.contenttype = contenttype;
        this.position = position;
        this.vastXml = vastXml;
        this.status = status;
        this.brand = brand;
        this.brandCategory = brandCategory;
        this.creativeAttributes=creativeAttributes;
    }
}
