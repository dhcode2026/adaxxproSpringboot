package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.country.ApiRequestCountry;
import com.adz.adzimpression.payload.country.ApiRequestCountryFilter;
import com.adz.adzimpression.payload.country.ApiResponseCountry;
import com.adz.adzimpression.payload.country.ApiResponseCountryFilter;
import com.adz.adzimpression.service.country.CountryService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/country")
@RequiredArgsConstructor
public class CountryController {

    private final CountryService countryService;

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @GetMapping("/getAllCountry")
    public ResponseEntity<ApiResponseCountry> getAllCountry()
    {
        return ResponseEntity.ok(countryService.getAllCountry());
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @PostMapping("/createCountry")
    public ResponseEntity<ApiResponseCountry> createCountry(@RequestBody ApiRequestCountry apiRequestCountry, HttpServletRequest header)
    {

        return ResponseEntity.status(HttpStatus.CREATED).body(countryService.createCountry(apiRequestCountry,header));
    }

    @PostMapping("/getCountryStateAndCity")
    public ResponseEntity<List<ApiResponseCountryFilter>> getCountryStateAndCity(@RequestBody ApiRequestCountryFilter requestCountryFilter)
    {
        return ResponseEntity.ok(countryService.getCountryStateAndCity(requestCountryFilter));
    }

}
