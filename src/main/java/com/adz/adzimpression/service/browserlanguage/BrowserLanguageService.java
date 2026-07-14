package com.adz.adzimpression.service.browserlanguage;

import com.adz.adzimpression.payload.browserlanguage.ApiRequestBrowserLanguage;
import com.adz.adzimpression.payload.browserlanguage.ApiResponseBrowserLanguage;
import jakarta.servlet.http.HttpServletRequest;

public interface BrowserLanguageService {
    ApiResponseBrowserLanguage getAllBrowserLanguage();

    ApiResponseBrowserLanguage createBrowserLanguage(ApiRequestBrowserLanguage apiRequestBrowserLanguage, HttpServletRequest header);

    ApiResponseBrowserLanguage getBrowserLanguageById(Long browserLanguageId);

    ApiResponseBrowserLanguage updateBrowserLanguageById(Long browserLanguageId, ApiRequestBrowserLanguage apiRequestBrowserLanguage,HttpServletRequest header);

    ApiResponseBrowserLanguage deleteBrowserLanguageById(Long browserLanguageIdm,HttpServletRequest header);
}
