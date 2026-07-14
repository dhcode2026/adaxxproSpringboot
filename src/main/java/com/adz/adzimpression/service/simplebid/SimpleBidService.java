package com.adz.adzimpression.service.simplebid;

import com.adz.adzimpression.payload.simplebid.ApiRequestSimpleBid;
import com.adz.adzimpression.payload.simplebid.ApiResponseSimpleBid;
import jakarta.servlet.http.HttpServletRequest;

public interface SimpleBidService {
    ApiResponseSimpleBid getAllSimpleBid();

    ApiResponseSimpleBid createSimpleBid(ApiRequestSimpleBid apiRequestSimpleBid, HttpServletRequest header);

    ApiResponseSimpleBid getSimpleBidById(Long simpleBidId);

    ApiResponseSimpleBid updateSimpleBidById(Long simpleBidId, ApiRequestSimpleBid apiRequestSimpleBid, HttpServletRequest header);

    ApiResponseSimpleBid deleteSimpleBidById(Long simpleBidId, HttpServletRequest header);
}
