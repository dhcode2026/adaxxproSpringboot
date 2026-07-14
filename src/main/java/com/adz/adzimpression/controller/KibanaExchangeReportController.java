package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.kibanaexchangereport.ApiRequestKibanaExchangeReport;
import com.adz.adzimpression.payload.kibanaexchangereport.ApiResponseKibanaExchangeReport;
import com.adz.adzimpression.service.kibabaexchangereport.KibanaExchangeReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/kibanaExchangeReport")
@RequiredArgsConstructor
public class KibanaExchangeReportController {

    private final KibanaExchangeReportService kibanaExchangeReportService;

    @PostMapping("/getAllKibanaExchangeReport")
    public ResponseEntity<?> getAllKibanaExchangeReport(@RequestBody ApiRequestKibanaExchangeReport request)
    {
        return ResponseEntity.ok(kibanaExchangeReportService.getAllKibanaExchangeReport(request));
    }
}
