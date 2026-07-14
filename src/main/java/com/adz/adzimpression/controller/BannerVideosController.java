package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.bannervideos.ApiRequestBannerVideos;
import com.adz.adzimpression.payload.bannervideos.ApiResponseBannerVideos;
import com.adz.adzimpression.service.bannervideos.BannerVideosService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/bannerVideos")
@RequiredArgsConstructor
public class BannerVideosController {

    private final BannerVideosService bannerVideosService;

    @GetMapping("/getAllBannerVideos")
    public ResponseEntity<ApiResponseBannerVideos> getAllBannerVideos()
    {
        return ResponseEntity.ok(bannerVideosService.getAllBannerVideos());
    }

    @PutMapping("/updateBannerVideosById/{id}")
    public ResponseEntity<ApiResponseBannerVideos> updateBannerVideosById(@PathVariable Long id, @RequestBody ApiRequestBannerVideos apiRequestBannerVideos, HttpServletRequest header)
    {
        return ResponseEntity.ok(bannerVideosService.updateBannerVideosById(id,apiRequestBannerVideos,header));
    }

    @GetMapping("/getBannerVideosById/{id}")
    public ResponseEntity<ApiResponseBannerVideos> getBannerVideosById(@PathVariable Long id)
    {
        return ResponseEntity.ok(bannerVideosService.getBannerVideosById(id));
    }
}
