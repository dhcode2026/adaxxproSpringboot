package com.adz.adzimpression.service.categoryvalue;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Category;
import com.adz.adzimpression.model.CategoryValue;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.categoryvalue.ApiRequestCategoryValue;
import com.adz.adzimpression.payload.categoryvalue.ApiResponseCategoryValue;
import com.adz.adzimpression.payload.categoryvalue.CategoryValueData;
import com.adz.adzimpression.payload.categoryvalue.InformationCategoryValue;
import com.adz.adzimpression.repository.CategoryRepository;
import com.adz.adzimpression.repository.CategoryValueRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
@AllArgsConstructor
public class CategoryValueServiceImpl implements CategoryValueService{


    private ModelMapper mapper;
    private CategoryValueRepository categoryValueRepository;
    private CategoryRepository categoryRepository;
    private AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseCategoryValue getAllCategoryValue() {

        List<InformationCategoryValue> informationCategoryValues=categoryValueRepository.findAll()
                .stream().map(this::mapToInfo).toList();

        return buildResponse(200,informationCategoryValues,"All category values retrieved successfully.");
    }

    @Override
    public ApiResponseCategoryValue createCategoryValue(Long categoryId,ApiRequestCategoryValue apiRequestCategoryValue, HttpServletRequest header) {

        Category category=categoryRepository.findById(categoryId)
                .orElseThrow(()->new ResourceNotFoundException(404,ResourceType.CATEGORY,"category not found"));
        CategoryValue categoryValue=mapper.map(apiRequestCategoryValue,CategoryValue.class);
        categoryValue.setCategory(category);
        CategoryValue savedCategoryValue=categoryValueRepository.save(categoryValue);
        auditLogService.auditlogsave("CategoryValue",savedCategoryValue.getCategoryValueId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestCategoryValue);

        return buildResponse(201,Collections.singletonList(mapToInfo(savedCategoryValue)),"Category value created successfully.");
    }

    @Override
    public ApiResponseCategoryValue getCategoryValueById(Long categoryValueId)
    {
       CategoryValue categoryValue=findByIdOrThrow(categoryValueId);
       return buildResponse(200,Collections.singletonList(mapToInfo(categoryValue)),"Category value retrieved successfully.");
    }

    @Override
    public ApiResponseCategoryValue updateCategoryValueById(Long categoryValueId, ApiRequestCategoryValue apiRequestCategoryValue,HttpServletRequest header) {

        CategoryValue categoryValue=findByIdOrThrow(categoryValueId);
        categoryValue.setName(apiRequestCategoryValue.getName());
        categoryValue.setValue(apiRequestCategoryValue.getValue());
        CategoryValue updatedCategoryValue=categoryValueRepository.save(categoryValue);
        auditLogService.auditlogsave("CategoryValue",updatedCategoryValue.getCategoryValueId(), Long.valueOf(header.getHeader("userId")),"Updated",apiRequestCategoryValue);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedCategoryValue)),"Category value updated successfully.");

    }

    @Override
    public ApiResponseCategoryValue deleteCategoryValueById(Long categoryValueId,HttpServletRequest header) {

        CategoryValue categoryValue=findByIdOrThrow(categoryValueId);
        categoryValueRepository.delete(categoryValue);

        auditLogService.auditlogsave("CategoryValue",categoryValueId, Long.valueOf(header.getHeader("userId")),"Deleted",categoryValueId);

        return buildResponse(200,Collections.singletonList(mapToInfo(categoryValue)),"Category value deleted successfully.");
    }

    private InformationCategoryValue mapToInfo(CategoryValue categoryValue)
    {
        return mapper.map(categoryValue, InformationCategoryValue.class);
    }

    private CategoryValue findByIdOrThrow(Long categoryValueId)
    {
        return categoryValueRepository.findById(categoryValueId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.CATEGORY_VALUE,"category value not found"));
    }

    private ApiResponseCategoryValue buildResponse(int statusCode, List<InformationCategoryValue> data, String message)
    {
        return new ApiResponseCategoryValue(statusCode,new CategoryValueData(data==null?Collections.emptyList():data),message);
    }
}
