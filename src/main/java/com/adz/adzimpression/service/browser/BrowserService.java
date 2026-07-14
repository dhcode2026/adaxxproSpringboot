package com.adz.adzimpression.service.browser;

import com.adz.adzimpression.payload.browser.ApiRequestBrowser;
import com.adz.adzimpression.payload.browser.ApiResponseBrowser;
import jakarta.servlet.http.HttpServletRequest;

public interface BrowserService {
    ApiResponseBrowser getAllBrowser();

    ApiResponseBrowser createBrowser(ApiRequestBrowser apiRequestBrowser, HttpServletRequest header);

    ApiResponseBrowser getBrowserById(Long browserId);

    ApiResponseBrowser updateBrowserById(Long browserId, ApiRequestBrowser apiRequestBrowser,HttpServletRequest header);

    ApiResponseBrowser deleteBrowserById(Long browserId,HttpServletRequest header);
}
