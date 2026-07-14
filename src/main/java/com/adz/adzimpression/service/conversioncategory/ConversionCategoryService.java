package com.adz.adzimpression.service.conversioncategory;

import com.adz.adzimpression.payload.conversioncategory.ApiRequestConversionCategory;
import com.adz.adzimpression.payload.conversioncategory.ApiResponseConversionCategory;
import jakarta.servlet.http.HttpServletRequest;

public interface ConversionCategoryService {
    ApiResponseConversionCategory getAllConversionCategory();

    ApiResponseConversionCategory createConversionCategory(ApiRequestConversionCategory apiRequestConversionCategory,HttpServletRequest httpServletRequest);
}
