package com.adz.adzimpression.service.deal;

import com.adz.adzimpression.payload.deal.ApiRequestDeal;
import com.adz.adzimpression.payload.deal.ApiResponseDeal;
import jakarta.servlet.http.HttpServletRequest;

public interface DealService {
    ApiResponseDeal getAllDeal();

    ApiResponseDeal createDeal(ApiRequestDeal apiRequestDeal, HttpServletRequest header);

    ApiResponseDeal getDealById(Long dealId);

    ApiResponseDeal updateDealById(Long dealId, ApiRequestDeal apiRequestDeal,HttpServletRequest header);

    ApiResponseDeal deleteDealById(Long dealId,HttpServletRequest header);
}
