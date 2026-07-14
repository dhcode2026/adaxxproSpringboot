package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.category.ApiRequestCategory;
import com.adz.adzimpression.payload.category.ApiResponseCategory;
import com.adz.adzimpression.service.category.CategoryService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/category")
@AllArgsConstructor
public class CategoryController {

    private CategoryService categoryService;

    @GetMapping("/getAllCategory")
    public ResponseEntity<ApiResponseCategory> getAllCategory()
    {
        return ResponseEntity.ok(categoryService.getAllCategory());
    }

    @GetMapping("/getCategoryById/{categoryId}")
    public ResponseEntity<ApiResponseCategory> getCategoryById(@PathVariable  Long categoryId)
    {
        return ResponseEntity.status(HttpStatus.OK).body(categoryService.getCategoryById(categoryId));
    }

    @PostMapping("/createCategory")
    public ResponseEntity<ApiResponseCategory> createCategory(@RequestBody ApiRequestCategory apiRequestCategory , HttpServletRequest header)
    {
       return  ResponseEntity.status(HttpStatus.CREATED).body(categoryService.createCategory(apiRequestCategory,header));
    }

    @PutMapping("/updateCategoryById/{categoryId}")
    public ResponseEntity<ApiResponseCategory> updateCategoryById(@PathVariable  Long categoryId,@RequestBody ApiRequestCategory apiRequestCategory,HttpServletRequest header)
    {
       return  ResponseEntity.status(HttpStatus.OK).body(categoryService.updateCategoryById(categoryId,apiRequestCategory,header));
    }

    @DeleteMapping("/deleteCategoryById/{categoryId}")
    public ResponseEntity<ApiResponseCategory> deleteCategoryById(@PathVariable  Long categoryId,HttpServletRequest header)
    {
        return  ResponseEntity.status(HttpStatus.OK).body(categoryService.deleteCategoryById(categoryId,header));
    }


}


