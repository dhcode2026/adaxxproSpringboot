package com.adz.adzimpression.service.kibabaexchangereport;

import com.adz.adzimpression.payload.kibanaexchangereport.ApiRequestKibanaExchangeReport;
import com.adz.adzimpression.payload.kibanaexchangereport.ApiResponseKibanaExchangeReport;

public interface KibanaExchangeReportService {
    Object getAllKibanaExchangeReport(ApiRequestKibanaExchangeReport request);
}
