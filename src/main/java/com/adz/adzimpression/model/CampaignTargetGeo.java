package com.adz.adzimpression.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicReference;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CampaignTargetGeo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer campaignId;
    private Integer regionId;
    private Integer subregionId;
    private Integer countryId;
    private Integer stateId;
    @Column(name = "geo", columnDefinition = "numeric[]")
    private BigDecimal[] geo;
    private String latitude;
    private String longitude;
    private String range;
    private String cityId;
    @CreationTimestamp
    private LocalDateTime createdAt;

}
