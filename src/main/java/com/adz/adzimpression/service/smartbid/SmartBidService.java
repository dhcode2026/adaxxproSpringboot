package com.adz.adzimpression.service.smartbid;

import com.adz.adzimpression.payload.smartbid.ApiRequestSmartBid;
import com.adz.adzimpression.payload.smartbid.ApiResponseSmartBid;
import jakarta.servlet.http.HttpServletRequest;

public interface SmartBidService {
    ApiResponseSmartBid getAllSmartBid();

    ApiResponseSmartBid createSmartBid(ApiRequestSmartBid apiRequestSmartBid, HttpServletRequest header);

    ApiResponseSmartBid getSmartBidById(Long smartBidId);

    ApiResponseSmartBid updateSmartBidById(Long smartBidId, ApiRequestSmartBid apiRequestSmartBid, HttpServletRequest header);

    ApiResponseSmartBid deleteSmartBidById(Long smartBidId, HttpServletRequest header);
}
