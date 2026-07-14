package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.conversioncategory.ApiRequestConversionCategory;
import com.adz.adzimpression.payload.conversioncategory.ApiResponseConversionCategory;
import com.adz.adzimpression.service.conversioncategory.ConversionCategoryService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/conversionCategory")
@RequiredArgsConstructor
public class ConversionCategoryController {

    private final ConversionCategoryService conversionCategoryService;

    @GetMapping("/getAllConversionCategory")
    public ResponseEntity<ApiResponseConversionCategory> getAllConversionCategory() {
        return ResponseEntity.ok(conversionCategoryService.getAllConversionCategory());
    }

    @PostMapping("/createConversionCategory")
    public ResponseEntity<ApiResponseConversionCategory> createConversionCategory(@RequestBody ApiRequestConversionCategory apiResponseConversionCategory, HttpServletRequest httpServletRequest) {

        return ResponseEntity.status(HttpStatus.CREATED).body(conversionCategoryService.createConversionCategory(apiResponseConversionCategory,httpServletRequest));
    }
}
