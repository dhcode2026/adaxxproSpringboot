package com.adz.adzimpression.service.brand;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Brand;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.brand.*;
import com.adz.adzimpression.payload.brand.brandinfo.ApiResponseBrandInfo;
import com.adz.adzimpression.payload.brand.brandinfo.BrandInfoData;
import com.adz.adzimpression.payload.brand.brandinfo.InformationBrandInfo;
import com.adz.adzimpression.repository.BrandRepository;
import com.adz.adzimpression.repository.KibanaFormulaRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
public class BrandServiceImpl implements BrandService{


    private  BrandRepository brandRepository;
    private  KibanaFormulaRepository kibanaFormulaRepository;
    private  ModelMapper mapper;
    private  AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseBrand getAllBrand() {

       List<InformationBrand> informationBrands=brandRepository.findAllWithGroups()
               .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationBrands,"All brands retrieved successfully");
    }

    @Override
    public ApiResponseBrand createBrand(ApiRequestBrand apiRequestBrand, HttpServletRequest header) {
        Brand savedBrand=brandRepository.save(mapper.map(apiRequestBrand,Brand.class));
        auditLogService.auditlogsave("Brand",savedBrand.getBrandId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestBrand);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedBrand)),"Brand created successfully");
    }

    @Override
    public ApiResponseBrandInfo getBrandById(Long brandId) {

        Brand brand=findByIdOrThrow(brandId);
        InformationBrandInfo informationBrandInfo=mapper.map(brand,InformationBrandInfo.class);
        informationBrandInfo.setKibanaFormula(kibanaFormulaRepository.findAll());
       return new ApiResponseBrandInfo(200,new BrandInfoData(Collections.singletonList(informationBrandInfo)),"Brand data fetched success fully");
    }

    @Override
    public ApiResponseBrand updateBrandById(Long brandId, ApiRequestBrand apiRequestBrand,HttpServletRequest header) {

        Brand brand=findByIdOrThrow(brandId);
        brand.setBrandName(apiRequestBrand.getBrandName());
        brand.setBrandDomain(apiRequestBrand.getBrandDomain());
        brand.setNotes(apiRequestBrand.getNotes());
        brand.setBrandCategory(apiRequestBrand.getBrandCategory());
        Brand updatedBrand=brandRepository.save(brand);
        auditLogService.auditlogsave("Brand",brandId, Long.valueOf(header.getHeader("userId")),"Updated",apiRequestBrand);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedBrand)),"Brand updated successfully");
    }

    @Override
    public ApiResponseBrand deleteBrandById(Long brandId,HttpServletRequest header) {

        Brand brand=findByIdOrThrow(brandId);
        brandRepository.delete(brand);
        auditLogService.auditlogsave("Brand",brandId, Long.valueOf(header.getHeader("userId")),"Deleted",brandId);

        return buildResponse(200,Collections.singletonList(mapToInfo(brand)),"Brand deleted successfully");
    }

    @Override
    public ApiResponseBrand getBYDateRange(String range, Date startDate, Date endDate) {

        Date fromDate;
        Date toDate;

        ZoneId zoneId = ZoneId.systemDefault();

        if (range != null && !range.isEmpty()) {

            LocalDate today = LocalDate.now();

            switch (range.toUpperCase()) {

                case "TODAY":
                    fromDate = Date.from(
                            today.atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            today.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                case "YESTERDAY":
                    LocalDate yesterday = today.minusDays(1);
                    fromDate = Date.from(
                            yesterday.atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            yesterday.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                case "LAST_2_DAYS":
                    fromDate = Date.from(
                            today.minusDays(2).atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            today.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                case "LAST_7_DAYS":
                    fromDate = Date.from(
                            today.minusDays(7).atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            today.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                case "LAST_30_DAYS":
                    fromDate = Date.from(
                            today.minusDays(30).atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            today.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                default:
                    throw new RuntimeException("Invalid range value");
            }

        }

        else {

            if (startDate == null || endDate == null) {
                throw new RuntimeException("startDate and endDate are required");
            }

            LocalDate startLocalDate = startDate.toInstant()
                    .atZone(zoneId)
                    .toLocalDate();

            LocalDate endLocalDate = endDate.toInstant()
                    .atZone(zoneId)
                    .toLocalDate()
                    .minusDays(1);

            fromDate = Date.from(
                    startLocalDate.atStartOfDay(zoneId).toInstant()
            );

            toDate = Date.from(
                    endLocalDate.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
            );
        }

        List<InformationBrand> informationBrands=brandRepository.findByCreatedAtBetween(fromDate, toDate)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200, informationBrands, "Data fetched successfully");
    }


    @Override
    public ApiResponseBrand updateStatus(Long brandId, Integer status,HttpServletRequest header) {

        Brand brand=findByIdOrThrow(brandId);
        brand.setStatus(status);
        Brand updatedBrand=brandRepository.save(brand);
        auditLogService.auditlogsave("Brand",brandId, Long.valueOf(header.getHeader("userId")),"Status Updated",brandId);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedBrand)),"status updated successfully");
    }

    @Override
    public ApiResponseBrand getStatus(Integer status) {

        List<InformationBrand> informationBrands = brandRepository.findByStatus(status)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200, informationBrands, "Brand fetched successfully");
    }



    @Override
    public ApiResponseBrand     searchBrand(String brandName) {

        List<InformationBrand> informationBrands=brandRepository.searchByNameOrId(brandName)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationBrands,"Brand fetched successfully");
    }

    @Override
    public ApiResponseBrand getBrandWithGroupById(Long brandId) {

        List<InformationBrand> informationBrands=brandRepository.findBrandWithGroupById(brandId)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationBrands,"Brand fetched successfully");
    }

    @Override
    public ApiResponseBrand getBrandList(List<Long> brandId) {


        List<InformationBrand> informationBrands=brandRepository.findAllById(brandId)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationBrands,"Brand fetched successfully");

    }

    private InformationBrand mapToInfo(Brand brand)
    {
        return mapper.map(brand, InformationBrand.class);
    }

    private Brand findByIdOrThrow(Long brandId)
    {
        return brandRepository.findById(brandId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.BRAND,"Brand Not Found"));
    }

    private ApiResponseBrand buildResponse(int statusCode, List<InformationBrand> data, String message)
    {
        return new ApiResponseBrand(statusCode,new BrandData(data==null?Collections.emptyList():data),message);
    }

}
