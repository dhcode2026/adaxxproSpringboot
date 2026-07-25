package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.kibanacountryarchived.ApiRequestKibanaCountryArchived;
import com.adz.adzimpression.payload.kibanacountryarchived.ApiResponseKibanaCountryArchived;

import com.adz.adzimpression.service.kibanacountryarchived.KibanaCountryArchivedService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequiredArgsConstructor
@RequestMapping("/KibanaCountryArchived")
public class KibanaCountryArchivedController {

    private final KibanaCountryArchivedService kibanaCountryArchivedService;

    @PostMapping("/getAllKibanaCountryArchived")
    public ResponseEntity<ApiResponseKibanaCountryArchived> getAllKibanaCountry(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestBody ApiRequestKibanaCountryArchived apiRequestKibanaCountryArchived) {
        return ResponseEntity.ok(kibanaCountryArchivedService.getAllKibanaCountry(
                apiRequestKibanaCountryArchived,
                page,
                size));
    }

}
