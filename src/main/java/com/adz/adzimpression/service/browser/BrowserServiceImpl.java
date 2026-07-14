package com.adz.adzimpression.service.browser;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Browser;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.browser.ApiRequestBrowser;
import com.adz.adzimpression.payload.browser.ApiResponseBrowser;
import com.adz.adzimpression.payload.browser.BrowserData;
import com.adz.adzimpression.payload.browser.InformationBrowser;
import com.adz.adzimpression.repository.BrowserRepository;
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
public class BrowserServiceImpl implements BrowserService {


    private  ModelMapper mapper;
    private  BrowserRepository browserRepository;
    private  AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseBrowser getAllBrowser() {

        List<InformationBrowser> informationBrowsers=browserRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationBrowsers,"Browsers retrieved successfully.");
    }

    @Override
    public ApiResponseBrowser createBrowser(ApiRequestBrowser apiRequestBrowser, HttpServletRequest header) {
        Browser savedBrowser=browserRepository.save(mapper.map(apiRequestBrowser,Browser.class));
        auditLogService.auditlogsave("Browsers",savedBrowser.getBrowserId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestBrowser);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedBrowser)),"Browser created successfully.");
    }

    @Override
    public ApiResponseBrowser getBrowserById(Long browserId) {

        Browser browser=findByIdOrThrow(browserId);
        return buildResponse(200,Collections.singletonList(mapToInfo(browser)),"Browser get successfully.");
    }

    @Override
    public ApiResponseBrowser updateBrowserById(Long browserId, ApiRequestBrowser apiRequestBrowser,HttpServletRequest header) {

        Browser browser=findByIdOrThrow(browserId);
        browser.setName(apiRequestBrowser.getName());
        Browser updatedBrowser=browserRepository.save(browser);
        auditLogService.auditlogsave("Browsers",updatedBrowser.getBrowserId(), Long.valueOf(header.getHeader("userId")),"Updated",apiRequestBrowser);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedBrowser)),"Browser updated successfully.");
    }

    @Override
    public ApiResponseBrowser deleteBrowserById(Long browserId,HttpServletRequest header) {

        Browser browser=findByIdOrThrow(browserId);
        browserRepository.delete(browser);
        auditLogService.auditlogsave("Browsers",browserId, Long.valueOf(header.getHeader("userId")),"Deleted",browserId);

        return buildResponse(200,Collections.singletonList(mapToInfo(browser)),"Browser deleted successfully.");
    }

    private InformationBrowser mapToInfo(Browser browser)
    {
        return mapper.map(browser,InformationBrowser.class);
    }

    private Browser findByIdOrThrow(Long browserId) {
        return browserRepository.findById(browserId)
                .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.BROWSER, "Browser not found"));
    }

    private ApiResponseBrowser buildResponse(int status, List<InformationBrowser> data, String message) {
        return new ApiResponseBrowser(status, new BrowserData(data==null?Collections.emptyList():data), message);
    }
}
