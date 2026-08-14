package com.adz.adzimpression.payload.kibanaexchangereport;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationKibanaExchangeReportHourly {

    private Long kibanaExchangeReportId;
    private Double mediaEcpm;
    private Double mediaSpend;
    private Long totalRequest;
    private Long totalResponse;

    private Long impression;

    private Long clicks;

    private String name;
    private Double totalFillRate;

    private Timestamp createdAt;

    private String aaexchange;

    private String reportDate;

}
