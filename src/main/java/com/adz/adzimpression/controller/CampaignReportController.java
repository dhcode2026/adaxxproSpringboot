package com.adz.adzimpression.controller;


import com.adz.adzimpression.payload.campaignreport.ApiRequestCampaignReport;
import com.adz.adzimpression.payload.campaignreport.CampaignReportResponse;
import com.adz.adzimpression.service.campaignreport.CampaignReportService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/campaignreport")
@RequiredArgsConstructor
public class CampaignReportController {

    private final CampaignReportService campaignreportservice;
    @PostMapping
    public ResponseEntity<?> campaignreport(@RequestBody ApiRequestCampaignReport request, HttpServletRequest header_request,@RequestParam int size, @RequestParam int page) {

      return ResponseEntity.ok(campaignreportservice.campaignreport(request,header_request,size,page));
    }
}
