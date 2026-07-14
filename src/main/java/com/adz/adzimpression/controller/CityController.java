package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.city.ApiRequestCity;
import com.adz.adzimpression.payload.city.ApiResponseCity;
import com.adz.adzimpression.service.city.CityService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/city")
@AllArgsConstructor
public class CityController {

    private final CityService cityService;

    @GetMapping("/getAllCity")
    public ResponseEntity<ApiResponseCity> getAllCity()
    {
      return   ResponseEntity.ok(cityService.getAllCity());
    }

    @PostMapping("/createCity")
    public ResponseEntity<ApiResponseCity> createCity(@RequestParam Long primaryRegionId, @RequestBody ApiRequestCity apiRequestCity, HttpServletRequest header)
    {
       return ResponseEntity.status(HttpStatus.CREATED).body(cityService.createCity(primaryRegionId,apiRequestCity,header));
    }

    @GetMapping("/getAllCityByStateId/{stateId}")
    public ResponseEntity<ApiResponseCity> getAllCityByStateId(@PathVariable Long stateId)
    {
        return   ResponseEntity.ok(cityService.getAllCityByStateId(stateId));
    }

}
