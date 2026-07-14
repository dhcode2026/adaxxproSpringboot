package com.adz.adzimpression.payload.onetimereport;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OneTimeReportResponse {
    private Long id;
    private String reportName;
    private LocalDateTime createdTime;
    private LocalDateTime expireTime;
    private String status;
    private String csvFilePath;
}

