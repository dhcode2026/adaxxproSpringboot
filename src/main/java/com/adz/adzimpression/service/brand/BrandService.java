package com.adz.adzimpression.service.brand;

import com.adz.adzimpression.payload.brand.ApiRequestBrand;
import com.adz.adzimpression.payload.brand.ApiResponseBrand;
import com.adz.adzimpression.payload.brand.brandinfo.ApiResponseBrandInfo;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Date;
import java.util.List;

public interface BrandService {
    ApiResponseBrand getAllBrand();

    ApiResponseBrand createBrand(ApiRequestBrand apiRequestBrand, HttpServletRequest httpServletRequest);

    ApiResponseBrandInfo getBrandById(Long brandId);

    ApiResponseBrand updateBrandById(Long brandId, ApiRequestBrand apiRequestBrand,HttpServletRequest httpServletRequest);

    ApiResponseBrand deleteBrandById(Long brandId,HttpServletRequest httpServletRequest);

    ApiResponseBrand getBYDateRange(String range,Date startDate,Date endDate);

    ApiResponseBrand updateStatus(Long brandId, Integer status,HttpServletRequest httpServletRequest);

    ApiResponseBrand getStatus(Integer status);

    ApiResponseBrand searchBrand(String brandName);

    ApiResponseBrand getBrandWithGroupById(Long brandId);

    ApiResponseBrand getBrandList(List<Long> brandId);
}
