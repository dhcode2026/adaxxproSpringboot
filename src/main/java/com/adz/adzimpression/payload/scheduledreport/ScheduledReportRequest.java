package com.adz.adzimpression.payload.scheduledreport;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.adz.adzimpression.util.StringOrArrayToListDeserializer;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScheduledReportRequest {
    private String name;
    private Integer reportType;
    private Integer dimension;
    private String interval;
    private Boolean conversionPixels;
    private String duration;
    private String repeatType;
    private LocalDate startDate;
    private String startTime;
    private LocalDate endDate;
    private List<Long> campaignIds;
    @JsonDeserialize(using = StringOrArrayToListDeserializer.class)
    private List<String> emails;
    private Long advertiserId;
    private Long accountId;
}

