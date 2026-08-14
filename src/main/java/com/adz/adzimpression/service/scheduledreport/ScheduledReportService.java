package com.adz.adzimpression.service.scheduledreport;

import com.adz.adzimpression.payload.scheduledreport.ScheduledReportRequest;
import com.adz.adzimpression.payload.scheduledreport.ScheduledReportResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ScheduledReportService {
    ScheduledReportResponse createSchedule(ScheduledReportRequest req, Long userId);
    Page<ScheduledReportResponse> getSchedulesByUser(Long userId, int page , int size);
    ScheduledReportResponse generateReportNow(Long scheduleId, Long userId);
    ScheduledReportResponse updateStatus(Long scheduleId, Integer status, Long userId);
}

