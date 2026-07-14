package com.adz.adzimpression.service.evaluationperiod;

import com.adz.adzimpression.payload.evaluationperiod.ApiRequestEvaluationPeriod;
import com.adz.adzimpression.payload.evaluationperiod.ApiResponseEvaluationPeriod;
import jakarta.servlet.http.HttpServletRequest;

public interface EvaluationPeriodService {
    ApiResponseEvaluationPeriod getAllEvaluationPeriod();

    ApiResponseEvaluationPeriod createEvaluationPeriod(ApiRequestEvaluationPeriod apiRequestEvaluationPeriod, HttpServletRequest header);
}
