package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.bannersize.ApiRequestBannerSize;
import com.adz.adzimpression.payload.bannersize.ApiResponseBannerSize;
import com.adz.adzimpression.service.bannersize.BannerSizeService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("bannerSize")
@RequiredArgsConstructor
public class BannerSizeController {

    private final BannerSizeService bannerSizeService;

    @GetMapping("/getAllBannerSize")
    public ResponseEntity<ApiResponseBannerSize> getAllBannerSize()
    {
        return ResponseEntity.ok(bannerSizeService.getAllBannerSize());
    }

    @PostMapping("/createBannerSize")
    public ResponseEntity<ApiResponseBannerSize>  createBannerSize(@RequestBody ApiRequestBannerSize apiRequestBannerSize, HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(bannerSizeService.createBannerSize(apiRequestBannerSize,header));
    }
}
