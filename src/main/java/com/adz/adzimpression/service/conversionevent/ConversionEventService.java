package com.adz.adzimpression.service.conversionevent;

import com.adz.adzimpression.payload.conversionevent.ApiRequestConversionEvent;
import com.adz.adzimpression.payload.conversionevent.ApiResponseConversionEvent;
import jakarta.servlet.http.HttpServletRequest;

public interface ConversionEventService {
    ApiResponseConversionEvent getAllConversionEvent(ApiRequestConversionEvent request,HttpServletRequest header);

    ApiResponseConversionEvent createConversionEvent(ApiRequestConversionEvent request, HttpServletRequest header);

    ApiResponseConversionEvent getConversionEventById(Long conversionEventId);

    ApiResponseConversionEvent updateConversionEventById(Long conversionEventId, ApiRequestConversionEvent request,HttpServletRequest header);

    ApiResponseConversionEvent deleteConversionEventById(Long conversionEventId,HttpServletRequest header);
}
