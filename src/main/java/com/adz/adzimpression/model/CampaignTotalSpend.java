package com.adz.adzimpression.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name = "campaign_hourly_history_table")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CampaignTotalSpend implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "campaign_id")
    private Long campaignId;

    @Column(name = "hourly_cost")
    private Double hourlyCost;

    @Column(name = "is_hourly_expired")
    private Boolean isHourlyExpired;
}