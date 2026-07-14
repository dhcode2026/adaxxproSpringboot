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
import java.time.LocalDate;

@Entity
@Table(name = "campaign_videos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CampaignVideos implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JsonBackReference
    @JoinColumn(name = "campaign_id")
    private Campaign campaign;

    private String placementType;
    private String rollPosition;
    private String playerSize;
    private String skippableAds;
    private String playbackMethod;
    private String rewardStatus;
    private String orientationMatching;
    private String audienceCapture;
    private String audio;
    @UpdateTimestamp
    private LocalDate updatedAt;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate createdAt;

}
