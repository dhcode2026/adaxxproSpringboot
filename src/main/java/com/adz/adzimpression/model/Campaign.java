package com.adz.adzimpression.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "campaigns")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Campaign implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private List<String> blockedCategory;
    private String blockedAdvertiser;

    private Float platformFee;
    private String customerId;
    private String subId;
    private LocalDateTime activateTime;
    private LocalDateTime expireTime;
    private Double cost;
    private String adDomain;
    private Long createdUserId;
    private Integer clicks;
    private String pagePosition;
    private List<Integer> banners;
    private List<Integer> videos;
    private List<Integer> audios;
    private List<Integer> natives;
    private String externdName;
    private List<Integer> rules;
    @Column(columnDefinition = "text")
    private String dayPartingUtc;
    @Column(columnDefinition = "text")
    private String capspec;
    private Integer capcount;
    private Integer capexpire;
    private String capunit;
    private String location;
    private String appWebId;
    private String appWebName;
    private List<Integer> deals;
    private Boolean excludeAdsTxt;
    @Column(columnDefinition = "text")
    private String forensiq;
    private Double dailyCost;
    @UpdateTimestamp
    private LocalDate updatedAt;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate createdAt;
    private LocalDateTime deletedAt;
    private Double hourlyCost;
    private String exchanges;
    private String regions;
    private Integer targetId;
    private Integer spendrate;
    private Integer pixels;
    private Integer wins;
    private Integer bids;
    private String name;
    private String status;
    private String conversionType;
    private Double budgetLimitDaily;
    private Double budgetLimitHourly;
    private Double totalBudget;
    private Integer bid;
    private Long mmpId;
    private String shard;
    private Boolean targetDirect;
    private Boolean optMade;
    private Boolean optSupply;
    private String audioType;
    private Double price;
    @Column(columnDefinition = "text")
    private String iabCategory;
    private String cpmBid;
    private Integer flightDate;
    private Integer nativeAds;
    private String mmpName;

    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "group_id")
    private Groups groups;
    private Boolean usebid;
    private Boolean crossDevice;
    private List<Long> linkedAds;
    private String allTime;
    private String impressionCap;
    private String impressionType;
    private String bidShading;
    private String osversionOption;
    private Boolean deviceId;
    private Boolean userAgent;
    private String pattern;
    private String learningScope;
    private String flightStartdate;
    private String flightEnddate;
    private String serviceProvider;
    private String optimize;
    private String dollarGoal;
    private String dollarGoal1;
    private String goalStatus;
    private Boolean primaryConversion;
    private String trackConversions;
    private Boolean click_through_conversion;
    private Boolean view_through_conversion;
    private String lookBackWindow;
    private String lookBackWindow1;
    private String optimizeDomain;
    private Boolean optimizationSettings;
    private String minimumBid;
    private String bidStep;
    private String impressionThreshold;
    private String smartDisable;
    private String learnBudget;
    private String smartGoalType;
    private String conversionAt;
    private Boolean chromePrivacy;
    private String sandboxAttribution;
    private String countConversion;
    private String conversionUser;
    private String measureViewability;
    private String provider;
    private String standard;
    private String samplingRate;
    private Boolean advancedVideo;
    private Boolean advancedAudio;
    private String pageFold;
    private Boolean brandProduction;
    private String captureClicks;
    private String captureConversion;
    private Boolean addOptimization;
    private String goalStr;
    private String evalutionGroup;
    private String evalutionPeriod;
    private String sampleSizeValue;
    private String sampleValue;
    private String controlGroupSize;
    private String controlGroupSov;
    private String notes;
    private String complete_25;
    private String complete_50;
    private String complete_75;
    private String complete_100;
    private String conversion;
    private Boolean brandProtection;
    private Long agencyId;
    private Long advertiserId;
    private Long userId;

    private Integer totalClicks;
    private Integer totalCost;
    private Double ctr;
    private Double winPercentage;
    private Double impressionsWon;
    private BigDecimal totalRevenue;
    private BigDecimal epc;
    private  Double totalSpend;
    private Double platformMargin;
    private String campaignType;
    private Double targetCpc;
    private Double actualPrice=0.0;

    private Double bidshadingMultiplier;
    private Double bidMultiplier;

    private String fileName;
    private String radiusUnit;
    private String hyperlocalType;
    private Double predictedCtr;
    private Integer billingStatus=0;

    @Column(columnDefinition = "text")
    private String mmpImpressionTrackingUrl;
    @Column(columnDefinition = "text")
    private String mmpClickTrackingUrl;
    private String destinationUrl;
    private String impressionTrackingUrl;

    @OneToOne(mappedBy = "campaign",fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private CampaignTargetDevices  campaignTargetDevices;

    @OneToOne(mappedBy = "campaign",fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private Pacing  pacing;

    @OneToOne(mappedBy = "campaign", fetch = FetchType.EAGER,cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private CampaignVideos  campaignVideos;

    @OneToMany(mappedBy = "campaign", fetch = FetchType.EAGER,cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private Set<CampaignOsVersions> campaignOsVersions;


    @OneToMany(mappedBy = "campaign",fetch = FetchType.EAGER,cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonManagedReference
    private Set<CampaignInventory> campaignInventories;

    @OneToMany(mappedBy = "campaign",fetch = FetchType.EAGER,cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonManagedReference
    private Set<CampaignDomain> campaignDomains;

    @OneToMany(mappedBy = "campaign",fetch = FetchType.EAGER,cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonManagedReference
    private Set<CampaignLocations> campaignLocations;

    @OneToMany(mappedBy = "campaign",fetch = FetchType.EAGER,cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonManagedReference
    private Set<CampaignGeoLocations> campaignGeoLocations;

    @OneToMany(mappedBy = "campaign",fetch = FetchType.EAGER,cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonManagedReference
    private Set<CampaignConversionEvent> campaignConversionEvents;

}