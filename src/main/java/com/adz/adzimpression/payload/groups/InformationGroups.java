package com.adz.adzimpression.payload.groups;

import com.adz.adzimpression.model.Campaign;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationGroups implements Serializable {


    private Long groupId;
    private String name;
    private String initialStatus;
    private String budgetType;
    private Double budget;
    private String impressionCap;
    private Integer impressionCaps;
    private String pacing;
    private String mmpToken;
    private String groupBudgetOptimization;
    private String frequencyCap;
    private String advertiserSpend;
    private Double rate;
    private Double maxAmount;
    private String footfall;
    private String cubicCampaign;
    private String reach;
    private Integer status;
    private String KPIMetric;
    private Integer KPIValue;
    private Date startDate;
    private Date endDate;
    private Date createdAt;
    private Date updatedAt;
    private Set<Campaign> campaigns;
}
