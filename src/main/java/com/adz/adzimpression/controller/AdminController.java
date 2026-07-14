package com.adz.adzimpression.controller;

import com.adz.adzimpression.service.advertiser.AdminService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/advertisers")
    public ResponseEntity<?> getAdvertiserList(@RequestHeader(value = "user_id", required = false) String userId) {
        return adminService.getAdvertiserList(userId);
    }

    @GetMapping("/accountmanagers")
    public ResponseEntity<?> getAccountManagerList(@RequestHeader(value = "user_id", required = false) String userId) {
        return adminService.getAccountManagerList(userId);
    }
}