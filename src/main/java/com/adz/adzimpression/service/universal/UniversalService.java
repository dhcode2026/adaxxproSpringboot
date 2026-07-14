package com.adz.adzimpression.service.universal;

import com.adz.adzimpression.payload.universal.ApiRequestUniversal;
import com.adz.adzimpression.payload.universal.ApiResponseUniversal;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Date;

public interface UniversalService {

    ApiResponseUniversal getUniversal();

    ApiResponseUniversal getUniversalById(Long universalId);

    ApiResponseUniversal createUniversal(ApiRequestUniversal apiRequestUniversal,HttpServletRequest header);

    ApiResponseUniversal updateStatus(Long universalId, Integer status, HttpServletRequest header);

    ApiResponseUniversal updateUniversal(Long universalId, ApiRequestUniversal apiRequestUniversal,HttpServletRequest header);

    ApiResponseUniversal getDateFilter(String range, Date startDate, Date endDate);

    ApiResponseUniversal deleteUniversal(Long universalId,HttpServletRequest header);

    ApiResponseUniversal getStatus(Integer status);

    ApiResponseUniversal searchUniversal(String universalName);

}
