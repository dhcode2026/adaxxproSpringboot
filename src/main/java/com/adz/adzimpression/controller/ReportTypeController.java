
package com.adz.adzimpression.controller;
import com.adz.adzimpression.payload.reporttype.ApiRequestReportType;
import com.adz.adzimpression.payload.reporttype.ApiResponseReportType;
import com.adz.adzimpression.service.Reporttype.ReportTypeService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/reportTypes")
@RequiredArgsConstructor
public class ReportTypeController {
     private final ReportTypeService reportTypeService;

    @GetMapping("/getAllReportTypes")
    public ResponseEntity<ApiResponseReportType> getAllReportType()
    {
        return ResponseEntity.ok(reportTypeService.getAllReportType());
    }

    @PostMapping("/createReportType")
    public ResponseEntity<ApiResponseReportType> createReportType(@RequestBody ApiRequestReportType apiRequestReportType)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(reportTypeService.createReportType(apiRequestReportType));
    }
}
