package com.adz.adzimpression.service.scheduledreport;

import com.adz.adzimpression.payload.scheduledreport.ScheduledReportRequest;
import com.adz.adzimpression.payload.scheduledreport.ScheduledReportResponse;

import java.util.List;

public interface ScheduledReportService {
    ScheduledReportResponse createSchedule(ScheduledReportRequest req, Long userId);
    List<ScheduledReportResponse> getSchedulesByUser(Long userId);
    ScheduledReportResponse generateReportNow(Long scheduleId, Long userId);
    ScheduledReportResponse updateStatus(Long scheduleId, Integer status, Long userId);
}

