package com.adz.adzimpression.service.conversion;

import com.adz.adzimpression.payload.conversion.ApiRequestConversion;
import com.adz.adzimpression.payload.conversion.ApiRequestCreateSelectedMacros;
import com.adz.adzimpression.payload.conversion.ApiResponseConversion;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Date;

public interface ConversionService {
    ApiResponseConversion getAllConversion(
            Integer page,
            Integer size,
            HttpServletRequest httpServletRequest);

    ApiResponseConversion createConversion(ApiRequestConversion apiRequestConversion,HttpServletRequest httpServletRequest);

    ApiResponseConversion getConversionById(Long conversionId,HttpServletRequest httpServletRequest);

    ApiResponseConversion updateConversionById(Long conversionId, ApiRequestConversion apiRequestConversion,HttpServletRequest httpServletRequest);

    ApiResponseConversion deleteConversionById(Long conversionId,HttpServletRequest httpServletRequest);

    ApiResponseConversion saveSelectedMacros(ApiRequestCreateSelectedMacros request,HttpServletRequest httpServletRequest);
}
