package com.adz.adzimpression.model;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "groups")
public class Groups implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long groupId;
    private String name;
    private String initialStatus;
    private String budgetType;
    private Double budget;
    private String mmpToken;
    private String impressionCap;
    private Integer impressionCaps;
    private String pacing;
    private String groupBudgetOptimization;
    private String frequencyCap;
    private String advertiserSpend;
    private Double rate;
    private Double maxAmount;
    private String footfall;
    private String cubicCampaign;
    private String reach;
    private Integer status=1;
    private String KPIMetric;
    private Integer KPIValue;

    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Date startDate;

    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Date endDate;

    @CreationTimestamp
    @Temporal(TemporalType.DATE)
    @Column(updatable = false)
    private Date createdAt;

    @UpdateTimestamp
    @Temporal(TemporalType.DATE)
    private Date updatedAt;

    @ManyToOne
    @JoinColumn(name = "brand_id")
    @JsonBackReference
    private Brand brand;

    @OneToMany(mappedBy = "groups",fetch = FetchType.EAGER)
    @JsonManagedReference
    private Set<Campaign> campaigns;



}
