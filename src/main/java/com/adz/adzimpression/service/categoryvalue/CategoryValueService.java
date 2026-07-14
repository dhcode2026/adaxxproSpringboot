package com.adz.adzimpression.service.categoryvalue;

import com.adz.adzimpression.payload.categoryvalue.ApiRequestCategoryValue;
import com.adz.adzimpression.payload.categoryvalue.ApiResponseCategoryValue;
import jakarta.servlet.http.HttpServletRequest;

public interface CategoryValueService {

    ApiResponseCategoryValue getAllCategoryValue();

    ApiResponseCategoryValue createCategoryValue(Long categoryId, ApiRequestCategoryValue apiRequestCategoryValue, HttpServletRequest header);

    ApiResponseCategoryValue getCategoryValueById(Long categoryValueId);

    ApiResponseCategoryValue updateCategoryValueById(Long categoryValueId, ApiRequestCategoryValue apiRequestCategoryValue,HttpServletRequest header);

    ApiResponseCategoryValue deleteCategoryValueById(Long categoryValueId,HttpServletRequest header);
}
