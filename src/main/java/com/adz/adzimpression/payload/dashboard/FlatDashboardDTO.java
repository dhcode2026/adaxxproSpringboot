package com.adz.adzimpression.payload.dashboard;

import lombok.Data;

@Data
public class FlatDashboardDTO {
    private Integer exchangeid;
    private String exchangename;
    private String date;
    private String adtype;
    private Long campaignid;
    private String campaignname;
    private Long adid;
    private String adname;
    private Double totalimpressions;
    private Long totalclicks;
    private Double totalSpend;
    private Long totalconversion;
    private Double totalctr;
}