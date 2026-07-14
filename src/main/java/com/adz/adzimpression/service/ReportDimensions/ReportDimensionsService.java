package com.adz.adzimpression.service.ReportDimensions;
import com.adz.adzimpression.payload.reportdimensions.ApiRequestReportDimensions;
import com.adz.adzimpression.payload.reportdimensions.ApiResponseReportDimensions;
public interface ReportDimensionsService {
    ApiResponseReportDimensions getAllReportDimensions();

    ApiResponseReportDimensions createReportDimensions(ApiRequestReportDimensions apiRequestReportDimensions);
}
