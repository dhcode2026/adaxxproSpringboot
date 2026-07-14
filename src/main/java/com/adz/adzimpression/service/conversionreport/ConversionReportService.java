package com.adz.adzimpression.service.conversionreport;

import com.adz.adzimpression.payload.conversionreport.ApiRequestConversionReport;
import jakarta.servlet.http.HttpServletRequest;

public interface ConversionReportService {
    Object getAllConversionReport(ApiRequestConversionReport request, HttpServletRequest header_request);
}
