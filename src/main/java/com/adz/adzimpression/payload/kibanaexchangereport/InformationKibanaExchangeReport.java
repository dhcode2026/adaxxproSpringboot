package com.adz.adzimpression.payload.kibanaexchangereport;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationKibanaExchangeReport {

    private Long kibanaExchangeReportId;
    private Double mediaEcpm;
    private Double mediaSpend;
    private Long totalRequest;
    private Long totalResponse;
    private Long impression;
    private Long clicks;
    private String name;
    private Double totalFillRate;
    private Date createdAt;
    private String aaexchange;
    private Long totalWin;
    private Long totalClicks;
    private Double revenue;
    private Long etotalrequest;
    private Long etotalresponse;
    private String bexchange;
    private String reportDate;
    private Double cmpBid;
    private Double platformMargin;
}