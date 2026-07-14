package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.deal.ApiRequestDeal;
import com.adz.adzimpression.payload.deal.ApiResponseDeal;
import com.adz.adzimpression.service.deal.DealService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/deal")
@RequiredArgsConstructor
public class DealController {

    private final DealService dealService;


    @GetMapping("/getAllDeal")
    public ResponseEntity<ApiResponseDeal> getAllDeal(){

        return ResponseEntity.ok(dealService.getAllDeal());
    }

    @PostMapping("/createDeal")
    public ResponseEntity<ApiResponseDeal> createDeal(@RequestBody ApiRequestDeal apiRequestDeal, HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(dealService.createDeal(apiRequestDeal,header));
    }

    @GetMapping("/getDealById/{dealId}")
    public ResponseEntity<ApiResponseDeal> getDealById(@PathVariable Long dealId)
    {
        return ResponseEntity.ok(dealService.getDealById(dealId));
    }

    @PutMapping("/updateDealById/{dealId}")
    public ResponseEntity<ApiResponseDeal> updateDealById(@PathVariable Long dealId,@RequestBody ApiRequestDeal apiRequestDeal,HttpServletRequest header)
    {
        return ResponseEntity.ok(dealService.updateDealById(dealId,apiRequestDeal,header));
    }

    @DeleteMapping("/deleteDealById/{dealId}")
    public ResponseEntity<ApiResponseDeal> deleteDealById(@PathVariable Long dealId,HttpServletRequest header)
    {
        return ResponseEntity.ok(dealService.deleteDealById(dealId,header));
    }
}
