package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.browser.ApiRequestBrowser;
import com.adz.adzimpression.payload.browser.ApiResponseBrowser;
import com.adz.adzimpression.service.browser.BrowserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/browser")
@AllArgsConstructor
public class BrowserController {

    private final BrowserService browserService;

    @GetMapping("/getAllBrowser")
    public ResponseEntity<ApiResponseBrowser> getAllBrowser()
    {
        return ResponseEntity.ok(browserService.getAllBrowser());
    }

    @PostMapping("/createBrowser")
    public ResponseEntity<ApiResponseBrowser> createBrowser(@RequestBody ApiRequestBrowser apiRequestBrowser, HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(browserService.createBrowser(apiRequestBrowser, header));
    }

    @GetMapping("/getBrowserById/{browserId}")
    public ResponseEntity<ApiResponseBrowser> getBrowserById(@PathVariable Long browserId)
    {
       return  ResponseEntity.ok(browserService.getBrowserById(browserId));
    }

    @PutMapping("/updateBrowserById/{browserId}")
    public ResponseEntity<ApiResponseBrowser> updateBrowserById(@PathVariable Long browserId,@RequestBody ApiRequestBrowser apiRequestBrowser,HttpServletRequest header)
    {
        return  ResponseEntity.ok(browserService.updateBrowserById(browserId,apiRequestBrowser,header));
    }

    @DeleteMapping("/deleteBrowserById/{browserId}")
    public ResponseEntity<ApiResponseBrowser> deleteBrowserById(@PathVariable Long browserId,HttpServletRequest header)
    {
      return ResponseEntity.ok(browserService.deleteBrowserById(browserId , header));
    }

}
