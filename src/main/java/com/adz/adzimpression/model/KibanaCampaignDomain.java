package com.adz.adzimpression.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class KibanaCampaignDomain {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long kibanaCampaignDomainId;
    private Long campaignId;
    private String requestId;
    private String creativeId;
    private String domainType;
    private String domain;
    private Integer clicks=0;
    private String conversionType;
    @Column(name = "cpm_bid")
    private Double CPMBid;
    private Integer impression=1;
    private Integer videoStart;
    private Integer video_25;
    private Integer video_50;
    private Integer video_75;
    private Integer video_100;
    private String exchange;
    private String impression_update_time;
    private String clicks_update_time;
    private String conversion_update_time;
    private String video_update_time;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
