package com.adz.adzimpression.service.browserlanguage;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.BrowserLanguage;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.browserlanguage.ApiRequestBrowserLanguage;
import com.adz.adzimpression.payload.browserlanguage.ApiResponseBrowserLanguage;
import com.adz.adzimpression.payload.browserlanguage.BrowserLanguageData;
import com.adz.adzimpression.payload.browserlanguage.InformationBrowserLanguage;
import com.adz.adzimpression.repository.BrowserLanguageRepository;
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
public class BrowserLanguageServiceImpl implements BrowserLanguageService {

    private  ModelMapper mapper;
    private  BrowserLanguageRepository browserLanguageRepository;
    private  AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseBrowserLanguage getAllBrowserLanguage() {

        List<InformationBrowserLanguage>  informationBrowserLanguages = browserLanguageRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationBrowserLanguages,"Successfully fetched all browser languages.");

    }

    @Override
    public ApiResponseBrowserLanguage createBrowserLanguage(ApiRequestBrowserLanguage apiRequestBrowserLanguage, HttpServletRequest header) {
        ;
        BrowserLanguage savedBrowserLanguage=browserLanguageRepository.save(mapper.map(apiRequestBrowserLanguage,BrowserLanguage.class));
        auditLogService.auditlogsave("BrowsersLanguage",savedBrowserLanguage.getBrowserLanguageId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestBrowserLanguage);

        return buildResponse(201,Collections.singletonList(mapToInfo(savedBrowserLanguage)),"Successfully created browser language.");
    }

    @Override
    public ApiResponseBrowserLanguage getBrowserLanguageById(Long browserLanguageId) {

        BrowserLanguage browserLanguage=findByIdOrThrow(browserLanguageId);
        return buildResponse(200,Collections.singletonList(mapToInfo(browserLanguage)),"Successfully fetched browser language.");
    }

    @Override
    public ApiResponseBrowserLanguage updateBrowserLanguageById(Long browserLanguageId, ApiRequestBrowserLanguage apiRequestBrowserLanguage,HttpServletRequest header) {

        BrowserLanguage browserLanguage=findByIdOrThrow(browserLanguageId);
        browserLanguage.setName(apiRequestBrowserLanguage.getName());
        BrowserLanguage updatedBrowserLanguage=browserLanguageRepository.save(browserLanguage);
        auditLogService.auditlogsave("BrowsersLanguage",updatedBrowserLanguage.getBrowserLanguageId(), Long.valueOf(header.getHeader("userId")),"Updated",apiRequestBrowserLanguage);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedBrowserLanguage)),"Successfully updated browser language.");
    }

    @Override
    public ApiResponseBrowserLanguage deleteBrowserLanguageById(Long browserLanguageId,HttpServletRequest header) {

        BrowserLanguage browserLanguage=findByIdOrThrow(browserLanguageId);
        browserLanguageRepository.delete(browserLanguage);
        auditLogService.auditlogsave("BrowsersLanguage",browserLanguageId, Long.valueOf(header.getHeader("userId")),"Deleted",browserLanguageId);

        return buildResponse(200,Collections.singletonList(mapToInfo(browserLanguage)),"Successfully deleted browser language.");
    }

    private InformationBrowserLanguage mapToInfo(BrowserLanguage browserLanguage)
    {
        return mapper.map(browserLanguage, InformationBrowserLanguage.class);
    }

    private BrowserLanguage findByIdOrThrow(Long browserLanguageId)
    {
        return browserLanguageRepository.findById(browserLanguageId)
                .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.BROWSER_LANGUAGE, "Browser language not found."));
    }

    private ApiResponseBrowserLanguage buildResponse(int status, List<InformationBrowserLanguage> data, String message)
    {
        return new ApiResponseBrowserLanguage(status, new BrowserLanguageData(data==null?Collections.emptyList():data), message);
    }
}
