package com.adz.adzimpression.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "campaign_target_devices")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CampaignTargetDevices implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JsonBackReference
    @JoinColumn(name = "campaign_id")

    private Campaign campaign;
    private String carrier;
    private String browserOption;
    private String browsers;
    private String browserLanguageOption;
    private String browserLanguages;
    private String modelOption;
    private String deviceType;
    private Boolean desktop;
    private Boolean phone;
    private Boolean tablet;
    private Boolean connectedTv;
    private List<Integer> iabWhitelist;
    private String make;
    private String all_makes;
    private String model;
    private List<Integer> deviceTypeList;
    @CreationTimestamp
    private LocalDateTime createdAt;

}
