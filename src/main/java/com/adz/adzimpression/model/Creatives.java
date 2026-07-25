package com.adz.adzimpression.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Creatives implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long creativesId;

//    audio
    private String customerId;
    private String subId;
    private String type;
    private Long campaignId;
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
    @Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime createdAt;
    @UpdateTimestamp
    @Column(updatable = false)
    private LocalDateTime updatedAt;
    @Column(length = 255)
    private String name;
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
    private String status="waiting for approval";
    private Long agencyId;
    private Long advertiserId;
    private Long userId;


//    image
    private Integer width;
    private Integer height;
    private Integer targetId;
    private String frequencySpec;
    private String frequencyExpire;
    private String frequencyCount;
    @Column(columnDefinition = "text")
    private String image;
    private String bannerSize;
    private String imageUpload;

//    Native

    private String nativeAssets;
    private String nativeLink;
    private String nativeTrkUrls;
    @Column(columnDefinition = "text")
    private String nativeJsTracker;
    private Integer nativeContext;
    private Integer nativeContextsubtyp;
    private Integer nativePlcmttype;
    private Integer nativePlcmtct;
    private String imageUrl;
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
    private String iconType;
    private String link;
    private Boolean linkToCampaign=false;
    private List<String> brandCategory;
    public Integer creativeAttributes;
    //    Videos
    private Integer vastVideoWidth;
    private Integer vastVideoHeight;
    private Integer vastVideoLinearity;
    private Integer vastVideoDuration;
    private String vastVideoType;
    private Integer vastVideoProtocol;
    private Integer vastVideoBitrate;
    private String mimeType;
    private String videoUrl;
    private String videoUpload;
    @Column(length = 32600)
    private String vastXml;

    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "brand_id")
    private Brand brands;
    private String creativePath;

}
