package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.billinghistory.ApiResponseBillingHistory;
import com.adz.adzimpression.service.billinghistory.BillingHistoryService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/billingHistory")
@AllArgsConstructor
public class BillingHistoryController {

    private BillingHistoryService billingHistoryService;

    @GetMapping("/getAllBillingHistory")
    public ResponseEntity<ApiResponseBillingHistory> getAllBillingHistory(
            @RequestParam Integer page,
            @RequestParam Integer size
    )
    {
        return ResponseEntity.ok(billingHistoryService.getAllBillingHistory(page, size));
    }
}
