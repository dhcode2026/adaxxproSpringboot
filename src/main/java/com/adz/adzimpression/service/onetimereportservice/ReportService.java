package com.adz.adzimpression.service.onetimereportservice;

import com.adz.adzimpression.payload.onetimereport.ApiRequestReport;
import com.adz.adzimpression.payload.onetimereport.OneTimeReportResponse;

import java.nio.file.Path;
import java.util.List;

public interface ReportService {
    String processReport(ApiRequestReport reportDto, Long userId);
    List<OneTimeReportResponse> getReportsByUser(Long userId);
    Path getReportFilePath(Long reportId, Long userId);
}
