package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.conversionreport.ApiRequestConversionReport;
import com.adz.adzimpression.service.conversionreport.ConversionReportService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/conversionReport")
@RequiredArgsConstructor
public class ConversionReportController {

    private final ConversionReportService conversionReportService;


    @PostMapping("/getAllConversionReport")
    public ResponseEntity<?> getAllConversionReport(@RequestBody ApiRequestConversionReport request , HttpServletRequest header_request) {

        return ResponseEntity.ok(conversionReportService.getAllConversionReport(request,header_request));
    }

}
