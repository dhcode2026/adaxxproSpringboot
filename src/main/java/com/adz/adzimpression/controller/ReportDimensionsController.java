package com.adz.adzimpression.controller;
import com.adz.adzimpression.payload.reportdimensions.ApiRequestReportDimensions;
import com.adz.adzimpression.payload.reportdimensions.ApiResponseReportDimensions;
import com.adz.adzimpression.payload.reporttype.ApiRequestReportType;
import com.adz.adzimpression.payload.reporttype.ApiResponseReportType;
import com.adz.adzimpression.service.ReportDimensions.ReportDimensionsService;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/reportdimensions")
@RequiredArgsConstructor

public class ReportDimensionsController {
    
         private final ReportDimensionsService reportDimensionsService;


    @GetMapping("/getAllReportDimensions")
    public ResponseEntity<ApiResponseReportDimensions> getAllReportDimensions()
    {
        return ResponseEntity.ok(reportDimensionsService.getAllReportDimensions());
    }

    @PostMapping("/createReportDimensions")
    public ResponseEntity<ApiResponseReportDimensions> createReportDimensions(@RequestBody ApiRequestReportDimensions apiRequestReportDimensions)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(reportDimensionsService.createReportDimensions(apiRequestReportDimensions));
    }
}
