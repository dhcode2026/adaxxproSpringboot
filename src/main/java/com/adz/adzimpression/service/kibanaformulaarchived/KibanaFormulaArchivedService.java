package com.adz.adzimpression.service.kibanaformulaarchived;

import com.adz.adzimpression.payload.kibanaformula.ApiRequestKibanaFormulaArchived;
import com.adz.adzimpression.payload.kibanaformula.ApiResponseKibanaFormulaArchived;
import com.adz.adzimpression.payload.kibanaformula.SummaryDailyDTO;
import com.adz.adzimpression.payload.kibanaformula.SummaryHourlyDTO;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface KibanaFormulaArchivedService {
    ApiResponseKibanaFormulaArchived getAllKibanaFormula();

    List<SummaryDailyDTO> getKibanaFormulaArchivedFilter(ApiRequestKibanaFormulaArchived apiRequestKibanaFormulaArchived);

    List<SummaryDailyDTO> getKibanaFormulaArchivedFilterDetails(ApiRequestKibanaFormulaArchived apiRequestKibanaFormulaArchived, HttpServletRequest request);

    List<SummaryHourlyDTO> getKibanaFormulaHourlyFilter(ApiRequestKibanaFormulaArchived apiRequestKibanaFormulaArchived,HttpServletRequest request);
}
