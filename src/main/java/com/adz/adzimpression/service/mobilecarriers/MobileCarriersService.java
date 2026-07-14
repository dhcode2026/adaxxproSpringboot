package com.adz.adzimpression.service.mobilecarriers;
import com.adz.adzimpression.payload.mobilecarriers.ApiRequestMobileCarriers;
import com.adz.adzimpression.payload.mobilecarriers.ApiResponseMobileCarriers;
import jakarta.servlet.http.HttpServletRequest;

public interface MobileCarriersService {
    ApiResponseMobileCarriers getAllMobileCarriers();

    ApiResponseMobileCarriers createMobileCarrier(ApiRequestMobileCarriers apiRequestMobileCarriers, HttpServletRequest header);
}
