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
import java.util.List;

@Entity
@Table(name = "banner_audios")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BannerAudio implements Serializable {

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
    @Column(precision = 15, scale = 6)
    private BigDecimal bidEcpm;
    private String cur;
    @Column(precision = 15, scale = 6)
    private BigDecimal totalCost;
    @Column(columnDefinition = "text")
    private String htmltemplate;
    private Integer bids;
    private Integer clicks;
    private Integer pixels;
    private Integer wins;
    @Column(precision = 15, scale = 6)
    private BigDecimal dailyBudget;
    @Column(precision = 15, scale = 6)
    private BigDecimal hourlyBudget;
    @Column(precision = 15, scale = 6)
    private BigDecimal dailyCost;
    @CreationTimestamp
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @Column(length = 255)
    private String name;
    private List<String> brandCategory;
    @Column(precision = 15, scale = 6)
    private BigDecimal hourlyCost;
    @Column(length = 255)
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
    @Column(columnDefinition = "text")
    private String extSpec;
    private List<Integer> attr;
    @Column(columnDefinition = "text")
    private String audio;
    private String audioUrl;
    @Column(columnDefinition = "text")
    private String impressionTrackingUrl;
    private String brandName;
    @Column(columnDefinition = "text")
    private String destinationUrl;
    private String contenttype;
    private String audioUpload;
    @Column(columnDefinition = "text")
    private String position;
    private String status;
    private Integer creativeAttributes;  
    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "brand_id")
    private Brand brand;

    public BannerAudio(String customerId, String subId, String type, Long campaignId, Long creativesId, LocalDateTime intervalStart, LocalDateTime intervalEnd, BigDecimal totalBudget, BigDecimal bidEcpm, String cur, BigDecimal totalCost, String htmltemplate, Integer bids, Integer clicks, Integer pixels, Integer wins, BigDecimal dailyBudget, BigDecimal hourlyBudget, BigDecimal dailyCost, LocalDateTime createdAt, LocalDateTime updatedAt, String name, BigDecimal hourlyCost, String deals, Integer audioDuration, Integer audioBitrate, Integer audioProtocol, Integer audioApi, List<Integer> rules, Integer interstitial, String widthRange, String heightRange, String widthHeightList, String extSpec, List<Integer> attr, String audio, String audioUrl, String impressionTrackingUrl, String brandName, String destinationUrl, String contenttype, String audioUpload, String position, String status, Brand brand,List<String> brandCategory, Integer creativeAttributes) {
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
        this.audioDuration = audioDuration;
        this.audioBitrate = audioBitrate;
        this.audioProtocol = audioProtocol;
        this.audioApi = audioApi;
        this.rules = rules;
        this.interstitial = interstitial;
        this.widthRange = widthRange;
        this.heightRange = heightRange;
        this.widthHeightList = widthHeightList;
        this.extSpec = extSpec;
        this.attr = attr;
        this.audio = audio;
        this.audioUrl = audioUrl;
        this.impressionTrackingUrl = impressionTrackingUrl;
        this.brandName = brandName;
        this.destinationUrl = destinationUrl;
        this.contenttype = contenttype;
        this.audioUpload = audioUpload;
        this.position = position;
        this.status = status;
        this.brand = brand;
        this.brandCategory = brandCategory;
        this.creativeAttributes = creativeAttributes;
    }
}
