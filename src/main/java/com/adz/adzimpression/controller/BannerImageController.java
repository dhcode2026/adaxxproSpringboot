package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.bannerimage.ApiRequestBannerImage;
import com.adz.adzimpression.payload.bannerimage.ApiResponseBannerImage;
import com.adz.adzimpression.payload.banners.ApiResponseBanners;
import com.adz.adzimpression.service.bannerimage.BannerImageService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("bannerImage")
@RequiredArgsConstructor
public class BannerImageController {

    private final BannerImageService bannerImageService;


    @GetMapping("/getAllBannerImage")
    public ResponseEntity<ApiResponseBannerImage> getAllBannerImage()
    {
        return ResponseEntity.ok(bannerImageService.getAllBannerImage());
    }

    @GetMapping("/getAllBanners")
    public ResponseEntity<ApiResponseBanners> getAllBanners(@RequestParam Long brandId)
    {
        return ResponseEntity.ok(bannerImageService.getAllBanners(brandId));
    }

    @GetMapping("/getFilter")
    public ResponseEntity<ApiResponseBanners> getFilter(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String type,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate minCreatedDate,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate maxCreatedDate
    )
    {
        return ResponseEntity.ok(bannerImageService.getFilter(status,type,minCreatedDate,maxCreatedDate));
    }

    @PutMapping("/updateBannerImage/{id}")
    public ResponseEntity<ApiResponseBannerImage> updateBannerImage(@PathVariable Long id,@RequestBody ApiRequestBannerImage apiRequestBannerImage, HttpServletRequest header)
    {
        return ResponseEntity.ok(bannerImageService.updateBannerImage(id,apiRequestBannerImage,header));
    }

    @GetMapping("/getBannerImageById/{id}")
    public ResponseEntity<ApiResponseBannerImage> getBannerImageById(@PathVariable Long id)
    {
        return ResponseEntity.ok(bannerImageService.getBannerImageById(id));
    }
}
