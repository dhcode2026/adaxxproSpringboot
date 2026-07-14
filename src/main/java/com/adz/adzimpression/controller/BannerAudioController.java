package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.banneraudio.ApiRequestBannerAudio;
import com.adz.adzimpression.payload.banneraudio.ApiResponseBannerAudio;
import com.adz.adzimpression.service.banneraudio.BannerAudioService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/bannerAudio")
@RequiredArgsConstructor
public class BannerAudioController {

    private final BannerAudioService bannerAudioService;

    @GetMapping("/getAllBannerAudio")
    public ResponseEntity<ApiResponseBannerAudio> getAllBannerAudio()
    {
        return ResponseEntity.ok(bannerAudioService.getAllBannerAudio());
    }

    @PutMapping("/updateBannerAudio/{id}")
    public ResponseEntity<ApiResponseBannerAudio> updateBannerAudio(@PathVariable Long id,@RequestBody ApiRequestBannerAudio apiRequestBannerAudio, HttpServletRequest header)
    {
        return ResponseEntity.ok(bannerAudioService.updateBannerAudio(id,apiRequestBannerAudio,header));
    }

    @GetMapping("/getBannerAudioById/{id}")
    public ResponseEntity<ApiResponseBannerAudio> getBannerAudioById(@PathVariable Long id)
    {
        return ResponseEntity.ok(bannerAudioService.getBannerAudioById(id));
    }
}
