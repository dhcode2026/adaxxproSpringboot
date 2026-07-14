package com.adz.adzimpression.payload.auditinglog;


import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class AuditinglogDatewiseRequest {
    private  Boolean needfilteredData;
    private LocalDate startDate;
    private LocalDate endDate;
}
