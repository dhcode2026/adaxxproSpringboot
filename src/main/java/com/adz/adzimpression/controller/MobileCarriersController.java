package com.adz.adzimpression.controller;
import com.adz.adzimpression.payload.mobilecarriers.ApiRequestMobileCarriers;
import com.adz.adzimpression.payload.mobilecarriers.ApiResponseMobileCarriers;
import com.adz.adzimpression.service.mobilecarriers.MobileCarriersService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/mobileCarriers")
@RequiredArgsConstructor
public class MobileCarriersController {
     private final MobileCarriersService mobileCarriersService;

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @GetMapping("/getAllMobileCarriers")
    public ResponseEntity<ApiResponseMobileCarriers> getAllMobileCarriers()
    {
        return ResponseEntity.ok(mobileCarriersService.getAllMobileCarriers());
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @PostMapping("/createMobileCarrier")
    public ResponseEntity<ApiResponseMobileCarriers> createMobileCarrier(@RequestBody ApiRequestMobileCarriers apiRequestMobileCarriers, HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(mobileCarriersService.createMobileCarrier(apiRequestMobileCarriers,header));
    }
}



