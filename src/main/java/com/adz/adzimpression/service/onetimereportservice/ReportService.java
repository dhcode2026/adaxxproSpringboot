package com.adz.adzimpression.service.onetimereportservice;

import com.adz.adzimpression.payload.onetimereport.ApiRequestReport;
import com.adz.adzimpression.payload.onetimereport.OneTimeReportResponse;
import org.springframework.data.domain.Page;

import java.nio.file.Path;
import java.util.List;

public interface ReportService {
    String processReport(ApiRequestReport reportDto, Long userId);
    Page<OneTimeReportResponse> getReportsByUser(Long userId, int page, int size);
    Path getReportFilePath(Long reportId, Long userId);
}
