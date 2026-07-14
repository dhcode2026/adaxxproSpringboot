package com.adz.adzimpression.controller;


import com.adz.adzimpression.payload.spendrevenue.ApiSpendAndRevenueRequest;
import com.adz.adzimpression.payload.spendrevenue.OverviewResponse;
import com.adz.adzimpression.service.spendrevenue.SpendRevenueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/spendandrevenue")
public class SpendAndRevenueController {

    private final SpendRevenueService spendrevenueservice;

    public SpendAndRevenueController(SpendRevenueService spendrevenueservice) {
        this.spendrevenueservice = spendrevenueservice;
    }

    @PostMapping
    public ResponseEntity<OverviewResponse> spendrevenue (@RequestBody ApiSpendAndRevenueRequest request) {
        OverviewResponse resp = spendrevenueservice.spendrevenue(request);
        return ResponseEntity.ok(resp);
    }


}
