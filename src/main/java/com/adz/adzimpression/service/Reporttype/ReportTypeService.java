package com.adz.adzimpression.service.Reporttype;
import com.adz.adzimpression.payload.reporttype.ApiRequestReportType;
import com.adz.adzimpression.payload.reporttype.ApiResponseReportType;
public interface ReportTypeService {
    ApiResponseReportType getAllReportType();

    ApiResponseReportType createReportType(ApiRequestReportType apiRequestReportType);
    
}
