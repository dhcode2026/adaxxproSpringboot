package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.primaryregion.ApiRequestPrimaryRegion;
import com.adz.adzimpression.payload.primaryregion.ApiResponsePrimaryRegion;
import com.adz.adzimpression.service.primaryregion.PrimaryRegionService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/primaryRegion")
@RequiredArgsConstructor
public class PrimaryRegionController {

    private final PrimaryRegionService primaryRegionService;

    @GetMapping("/getAllPrimaryRegion")
    public ResponseEntity<ApiResponsePrimaryRegion> getAllPrimaryRegion()
    {
       return  ResponseEntity.ok(primaryRegionService.getAllPrimaryRegion());
    }

    @PostMapping("/createPrimaryRegion")
    public ResponseEntity<ApiResponsePrimaryRegion> createPrimaryRegion(@RequestParam Long countryId, @RequestBody ApiRequestPrimaryRegion apiRequestPrimaryRegion, HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(primaryRegionService.createPrimaryRegion(countryId,apiRequestPrimaryRegion,header));
    }

    @GetMapping("/getAllPrimaryRegionByCountryId/{countryId}")
    public ResponseEntity<ApiResponsePrimaryRegion> getAllPrimaryRegionByCountryId(@PathVariable Long countryId)
    {
        return  ResponseEntity.ok(primaryRegionService.getAllPrimaryRegionByCountryId(countryId));
    }



}
