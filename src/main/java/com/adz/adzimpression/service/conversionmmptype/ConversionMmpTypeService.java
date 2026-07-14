package com.adz.adzimpression.service.conversionmmptype;

import com.adz.adzimpression.payload.conversionmmptype.ApiRequestConversionMmpType;
import com.adz.adzimpression.payload.conversionmmptype.ApiResponseConversionMmpType;
import jakarta.servlet.http.HttpServletRequest;

public interface ConversionMmpTypeService {
    ApiResponseConversionMmpType getAllConversionMmpType();

    ApiResponseConversionMmpType createConversionMmpType(ApiRequestConversionMmpType apiRequestConversionMmpType, HttpServletRequest header);
}
