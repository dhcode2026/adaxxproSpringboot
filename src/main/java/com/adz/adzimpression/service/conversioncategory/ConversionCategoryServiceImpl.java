package com.adz.adzimpression.service.conversioncategory;

import com.adz.adzimpression.model.ConversionCategory;
import com.adz.adzimpression.payload.conversioncategory.ApiRequestConversionCategory;
import com.adz.adzimpression.payload.conversioncategory.ApiResponseConversionCategory;
import com.adz.adzimpression.payload.conversioncategory.ConversionCategoryData;
import com.adz.adzimpression.payload.conversioncategory.InformationConversionCategory;
import com.adz.adzimpression.repository.ConversionCategoryRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
@AllArgsConstructor
public class ConversionCategoryServiceImpl implements ConversionCategoryService {

    private  ConversionCategoryRepository conversionCategoryRepository;
    private  ModelMapper modelMapper;
    private  AuditLogServiceImpl auditLogServiceImpl;

    @Override
    public ApiResponseConversionCategory getAllConversionCategory() {

        List<InformationConversionCategory> informationConversionCategoryList =
                conversionCategoryRepository.findAll()
                        .stream()
                        .map(c -> modelMapper.map(c, InformationConversionCategory.class))
                        .sorted(Comparator
                                .comparing((InformationConversionCategory c) ->
                                        "other".equalsIgnoreCase(c.getName()))
                                .thenComparing(InformationConversionCategory::getName,
                                        String.CASE_INSENSITIVE_ORDER))
                        .toList();
        return buildResponse(200,informationConversionCategoryList,"conversion category data fetched successfully");
    }

    @Override
    public ApiResponseConversionCategory createConversionCategory(ApiRequestConversionCategory request, HttpServletRequest httpServletRequest) {
        ConversionCategory conversionCategory=modelMapper.map(request,ConversionCategory.class);
        ConversionCategory savedConversionCategory= conversionCategoryRepository.save(conversionCategory);
        auditLogServiceImpl.auditlogsave("Convrsion Category",savedConversionCategory.getConversionCategoryId(), Long.valueOf(httpServletRequest.getHeader("userId")),"Created",request);
        return buildResponse(201, List.of(modelMapper.map(savedConversionCategory,InformationConversionCategory.class)),"conversion category created successfully");
    }


    private ApiResponseConversionCategory buildResponse(int stats, List<InformationConversionCategory> data, String message)
    {
        return new ApiResponseConversionCategory(stats,new ConversionCategoryData(data==null? Collections.emptyList():data),message);
    }
}
