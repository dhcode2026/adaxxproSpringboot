package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.categoryvalue.ApiRequestCategoryValue;
import com.adz.adzimpression.payload.categoryvalue.ApiResponseCategoryValue;
import com.adz.adzimpression.service.categoryvalue.CategoryValueService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/categoryValue")
@AllArgsConstructor
public class CategoryValueController {

    private final CategoryValueService categoryValueService;

    @GetMapping("/getAllCategoryValue")
    public ResponseEntity<ApiResponseCategoryValue> getAllCategoryValue()
    {
       return ResponseEntity.status(HttpStatus.OK).body(categoryValueService.getAllCategoryValue());
    }

    @PostMapping("/createCategoryValue")
    public ResponseEntity<ApiResponseCategoryValue> createCategoryValue(@RequestParam Long categoryId, @RequestBody ApiRequestCategoryValue apiRequestCategoryValue, HttpServletRequest header)
    {
       return ResponseEntity.status(HttpStatus.CREATED).body(categoryValueService.createCategoryValue(categoryId,apiRequestCategoryValue,header));
    }

    @GetMapping("/getCategoryValueById/{categoryValueId}")
    public ResponseEntity<ApiResponseCategoryValue> getCategoryValueById(@PathVariable Long categoryValueId)
    {
      return   ResponseEntity.status(HttpStatus.OK).body(categoryValueService.getCategoryValueById(categoryValueId));
    }

    @PutMapping("updateCategoryValueById/{categoryValueId}")
    public ResponseEntity<ApiResponseCategoryValue> updateCategoryValueById(@PathVariable Long categoryValueId,@RequestBody ApiRequestCategoryValue apiRequestCategoryValue,HttpServletRequest header)
    {
       return ResponseEntity.status(HttpStatus.OK).body(categoryValueService.updateCategoryValueById(categoryValueId,apiRequestCategoryValue,header));
    }

    @DeleteMapping("/deleteCategoryValueById/{categoryValueId}")
    public ResponseEntity<ApiResponseCategoryValue> deleteCategoryValueById(@PathVariable Long categoryValueId,HttpServletRequest header)
    {
       return  ResponseEntity.status(HttpStatus.OK).body(categoryValueService.deleteCategoryValueById(categoryValueId,header));
    }
}
