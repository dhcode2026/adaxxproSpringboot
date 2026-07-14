package com.adz.adzimpression.payload.groups;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestGroups {

    private String name;
    private String initialStatus;
    private String budgetType;
    private Double budget;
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
    private String KPIMetric;
    private Integer KPIValue;
    private Date startDate;
    private Date endDate;
}
