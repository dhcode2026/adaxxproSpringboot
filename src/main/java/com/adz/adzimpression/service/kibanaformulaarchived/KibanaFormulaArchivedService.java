package com.adz.adzimpression.service.kibanaformulaarchived;

import com.adz.adzimpression.payload.kibanaformula.ApiRequestKibanaFormulaArchived;
import com.adz.adzimpression.payload.kibanaformula.ApiResponseKibanaFormulaArchived;
import com.adz.adzimpression.payload.kibanaformula.SummaryDailyDTO;
import com.adz.adzimpression.payload.kibanaformula.SummaryHourlyDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface KibanaFormulaArchivedService {
    ApiResponseKibanaFormulaArchived getAllKibanaFormula();

    Page<SummaryDailyDTO> getKibanaFormulaArchivedFilter(ApiRequestKibanaFormulaArchived apiRequestKibanaFormulaArchived,int page, int size );

    Page<SummaryDailyDTO> getKibanaFormulaArchivedFilterDetails(ApiRequestKibanaFormulaArchived apiRequestKibanaFormulaArchived, HttpServletRequest request, int page, int size);

    List<SummaryHourlyDTO> getKibanaFormulaHourlyFilter(ApiRequestKibanaFormulaArchived apiRequestKibanaFormulaArchived,HttpServletRequest request);
}
