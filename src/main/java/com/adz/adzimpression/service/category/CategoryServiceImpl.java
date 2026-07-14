package com.adz.adzimpression.service.category;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Category;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.category.ApiRequestCategory;
import com.adz.adzimpression.payload.category.ApiResponseCategory;
import com.adz.adzimpression.payload.category.CategoryData;
import com.adz.adzimpression.payload.category.InformationCategory;
import com.adz.adzimpression.repository.CategoryRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import java.util.List;

@Service
@AllArgsConstructor
public class CategoryServiceImpl implements CategoryService{


    private ModelMapper mapper;
    private CategoryRepository categoryRepository;
    private AuditLogServiceImpl auditLogService;


    @Override
    public ApiResponseCategory getCategoryById(Long categoryId) {

        Category category=findByIdOrThrow(categoryId);
        return buildResponse(200,Collections.singletonList(mapToInfo(category)),"category fetched successfully");
    }

    @Override
    public ApiResponseCategory createCategory(ApiRequestCategory apiRequestCategory, HttpServletRequest header) {

        Category savedCategory=categoryRepository.save(mapper.map(apiRequestCategory,Category.class));
        auditLogService.auditlogsave("Category",savedCategory.getCategoryId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestCategory);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedCategory)),"category created successfully");
    }

    @Override
    public ApiResponseCategory getAllCategory() {

        List<InformationCategory> informationCategories=categoryRepository.findAllWithCategoryValue()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200, informationCategories, "categories fetched successfully"
        );
    }

    @Override
    public ApiResponseCategory updateCategoryById(Long categoryId, ApiRequestCategory apiRequestCategory,HttpServletRequest header) {

        Category category=findByIdOrThrow(categoryId);
        category.setName(apiRequestCategory.getName());
        category.setCategoryCode(apiRequestCategory.getCategoryCode());
        Category updatedCategory=categoryRepository.save(category);
        auditLogService.auditlogsave("Category",updatedCategory.getCategoryId(), Long.valueOf(header.getHeader("userId")),"Updated",apiRequestCategory);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedCategory)),"category updated successfully");
    }

    @Override
    public ApiResponseCategory deleteCategoryById(Long categoryId,HttpServletRequest header) {

        Category category=findByIdOrThrow(categoryId);
        categoryRepository.delete(category);
        auditLogService.auditlogsave("Category",categoryId, Long.valueOf(header.getHeader("userId")),"Deleted",categoryId);

        return buildResponse(200,Collections.singletonList(mapToInfo(category)),"category deleted successfully");
    }

    private InformationCategory mapToInfo(Category category)
    {
        return mapper.map(category, InformationCategory.class);
    }

    private Category findByIdOrThrow(Long categoryId)
    {
        return categoryRepository.findById(categoryId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.CATEGORY,"category not found"));
    }

    private ApiResponseCategory buildResponse(int status,List<InformationCategory> data,String message)
    {
        return new ApiResponseCategory(status,new CategoryData(data==null?Collections.emptyList():data),message);
    }
}

