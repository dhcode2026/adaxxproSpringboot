package com.adz.adzimpression.controller;


import com.adz.adzimpression.model.Billing;
import com.adz.adzimpression.payload.billing.ApiRequestBilling;
import com.adz.adzimpression.payload.billing.ApiResponseBilling;
import com.adz.adzimpression.payload.billing.BillingStatus;
import com.adz.adzimpression.service.billing.BillingService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/billings")
public class BillingController {

    @Autowired
    private BillingService  billingService;

    @GetMapping("/getAllBillings")
    public ResponseEntity<List<Billing>> getAllBillings() {
        return ResponseEntity.ok(billingService.getAllBillings());
    }



    @PostMapping("/createbilling")
    public ResponseEntity<?> createBilling(@RequestBody  ApiRequestBilling request,HttpServletRequest  header)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(billingService.createBilling(request,header));
    }

    @PostMapping("/updatestatusbilling")
    public ResponseEntity<?> updateBillingStatus(@RequestBody BillingStatus request, HttpServletRequest httpServletRequest)
    {
        return  ResponseEntity.ok(billingService.updatestatus(request,httpServletRequest));
    }








}
