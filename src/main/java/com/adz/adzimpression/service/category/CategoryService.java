package com.adz.adzimpression.service.category;

import com.adz.adzimpression.payload.category.ApiRequestCategory;
import com.adz.adzimpression.payload.category.ApiResponseCategory;
import jakarta.servlet.http.HttpServletRequest;

public interface CategoryService {

    ApiResponseCategory getCategoryById(Long categoryId);

    ApiResponseCategory createCategory(ApiRequestCategory apiRequestCategory, HttpServletRequest header);

    ApiResponseCategory getAllCategory();

    ApiResponseCategory updateCategoryById(Long categoryId, ApiRequestCategory apiRequestCategory, HttpServletRequest header);

    ApiResponseCategory deleteCategoryById(Long categoryId, HttpServletRequest header);
}
