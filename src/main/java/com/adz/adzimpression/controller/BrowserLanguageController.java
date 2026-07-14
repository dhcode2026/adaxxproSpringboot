package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.browserlanguage.ApiRequestBrowserLanguage;
import com.adz.adzimpression.payload.browserlanguage.ApiResponseBrowserLanguage;
import com.adz.adzimpression.service.browserlanguage.BrowserLanguageService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/browserLanguage")
@AllArgsConstructor
public class BrowserLanguageController {

    private  BrowserLanguageService browserLanguageService;

    @GetMapping("/getAllBrowserLanguage")
    public ResponseEntity<ApiResponseBrowserLanguage> getAllBrowserLanguage()
    {
        return ResponseEntity.status(HttpStatus.OK).body(browserLanguageService.getAllBrowserLanguage());
    }

    @PostMapping("/createBrowserLanguage")
    public ResponseEntity<ApiResponseBrowserLanguage> createBrowserLanguage(@RequestBody ApiRequestBrowserLanguage apiRequestBrowserLanguage, HttpServletRequest header)
    {
       return  ResponseEntity.status(HttpStatus.OK).body(browserLanguageService.createBrowserLanguage(apiRequestBrowserLanguage,header));
    }

    @GetMapping("/getBrowserLanguageById/{browserLanguageId}")
    public ResponseEntity<ApiResponseBrowserLanguage> getBrowserLanguageById(@PathVariable Long browserLanguageId)
    {
        return  ResponseEntity.status(HttpStatus.OK).body(browserLanguageService.getBrowserLanguageById(browserLanguageId));
    }

    @PutMapping("/updateBrowserLanguageById/{browserLanguageId}")
    public ResponseEntity<ApiResponseBrowserLanguage> updateBrowserLanguageById(@PathVariable Long browserLanguageId,@RequestBody ApiRequestBrowserLanguage apiRequestBrowserLanguage,HttpServletRequest header)
    {
      return ResponseEntity.status(HttpStatus.OK).body(browserLanguageService.updateBrowserLanguageById(browserLanguageId,apiRequestBrowserLanguage,header));
    }

    @DeleteMapping("deleteBrowserLanguageById/{browserLanguageId}")
    public ResponseEntity<ApiResponseBrowserLanguage> deleteBrowserLanguageById(@PathVariable Long browserLanguageId,HttpServletRequest header)
    {
      return  ResponseEntity.status(HttpStatus.OK).body(browserLanguageService.deleteBrowserLanguageById(browserLanguageId,header));
    }

}
