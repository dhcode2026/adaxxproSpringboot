package com.adz.adzimpression.payload.scheduledreport;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScheduledReportResponse {
    private Long id;
    private String name;
    private Integer reportType;
    private Integer dimension;
    private String interval;
    private String duration;
    private String repeatType;
    private LocalDate startDate;
    private String startTime;
    private LocalDate endDate;
    private String status;
    private List<Long> campaignIds;
    private String emails;
    private Long advertiserId;
    private Long accountId;
    private LocalDateTime createdAt;
    private Integer remainingReports;
}

