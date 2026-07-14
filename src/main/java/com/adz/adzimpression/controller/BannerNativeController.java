package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.bannernative.ApiRequestBannerNative;
import com.adz.adzimpression.payload.bannernative.ApiResponseBannerNative;
import com.adz.adzimpression.service.bannernative.BannerNativeService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("bannerNative")
@RequiredArgsConstructor
public class BannerNativeController {

    private final BannerNativeService bannerNativeService;

    @GetMapping("/getAllBannerNative")
    public ResponseEntity<ApiResponseBannerNative> getAllBannerNative()
    {
        return ResponseEntity.ok(bannerNativeService.getAllBannerNative());
    }

    @PutMapping("/updateBannerNative/{id}")
    public ResponseEntity<ApiResponseBannerNative> updateBannerNative(@PathVariable Long id, @RequestBody ApiRequestBannerNative apiRequestBannerNative, HttpServletRequest header)
    {
        return ResponseEntity.ok(bannerNativeService.updateBannerNative(id,apiRequestBannerNative,header));
    }

    @GetMapping("/getBannerNativeById/{id}")
    public ResponseEntity<ApiResponseBannerNative> getBannerNativeById(@PathVariable Long id)
    {
        return ResponseEntity.ok(bannerNativeService.getBannerNativeById(id));
    }
}
