package com.adz.adzimpression.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PublishInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long publishInventoryId;
    private String publisherId;
    private String adzType;
    private String publisherName;
    private String domain;
    private String category;
    private String country;
    private String region;
    private String city;
    private String exchange;
    private String format;
    private String deviceType;
    private String deviceMake;
    private String deviceModel;
    private String deviceOs;
    private String deviceOsVersion;
    private String adSize;
    private String deviceId;
    private Double maxBidFloor;
    private Double minBidFloor;
    private Double observedCPM;
    private LocalDate executionDate;
    @CreationTimestamp
    @Column(updatable = false)
    private Date createdAt;
    @UpdateTimestamp
    private Date updatedAt;

}
