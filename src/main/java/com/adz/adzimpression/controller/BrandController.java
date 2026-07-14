package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.brand.ApiRequestBrand;
import com.adz.adzimpression.payload.brand.ApiResponseBrand;
import com.adz.adzimpression.payload.brand.brandinfo.ApiResponseBrandInfo;
import com.adz.adzimpression.service.brand.BrandService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/brand")
@AllArgsConstructor
public class BrandController {

    private final BrandService brandService;


    @GetMapping("/getAllBrand")
    public ResponseEntity<ApiResponseBrand> getAllBrand()
    {
        return ResponseEntity.status(HttpStatus.OK).body(brandService.getAllBrand());
    }


    @PostMapping("/createBrand")
    public ResponseEntity<ApiResponseBrand> createBrand(@RequestBody ApiRequestBrand apiRequestBrand, HttpServletRequest httpServletRequest)
    {
       return ResponseEntity.status(HttpStatus.CREATED).body(brandService.createBrand(apiRequestBrand,httpServletRequest));
    }


    @GetMapping("/getBrandById/{brandId}")
    public ResponseEntity<ApiResponseBrandInfo> getBrandById(@PathVariable Long brandId)
    {
      return ResponseEntity.status(HttpStatus.OK).body(brandService.getBrandById(brandId));
    }


    @PutMapping("/updateBrandById/{brandId}")
    public ResponseEntity<ApiResponseBrand> updateBrandById(@PathVariable Long brandId,@RequestBody ApiRequestBrand apiRequestBrand,HttpServletRequest httpServletRequest)
    {
       return  ResponseEntity.status(HttpStatus.OK).body(brandService.updateBrandById(brandId,apiRequestBrand,httpServletRequest));
    }

    @DeleteMapping("/deleteBrandById/{brandId}")
    public ResponseEntity<ApiResponseBrand> deleteBrandById(@PathVariable Long brandId,HttpServletRequest httpServletRequest)
    {
        return   ResponseEntity.status(HttpStatus.OK).body(brandService.deleteBrandById(brandId,httpServletRequest));
    }


    @GetMapping("/getBYDateRange")
    public ResponseEntity<ApiResponseBrand> getBYDateRange(
            @RequestParam(name = "range",required = false) String range,
            @RequestParam(name = "startDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam(name = "endDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate
    )
    {
       return ResponseEntity.status(HttpStatus.OK).body(brandService.getBYDateRange(range,startDate,endDate));
    }


    @PutMapping("/updateStatus/{brandId}")
    public ResponseEntity<ApiResponseBrand> updateStatus(@PathVariable Long brandId,@RequestParam Integer status,HttpServletRequest httpServletRequest)
    {
        return ResponseEntity.status(HttpStatus.OK).body(brandService.updateStatus(brandId,status,httpServletRequest));
    }

    @GetMapping("/getStatus")
    public ResponseEntity<ApiResponseBrand> getStatus(@RequestParam Integer status)
    {
        return  ResponseEntity.status(HttpStatus.OK).body(brandService.getStatus(status));
    }

    @GetMapping("/searchBrand")
    public ResponseEntity<ApiResponseBrand> searchBrand(@RequestParam String brandName)
    {
       return  ResponseEntity.status(HttpStatus.OK).body(brandService.searchBrand(brandName));
    }

    @GetMapping("/getBrandWithGroupById")
    public ResponseEntity<ApiResponseBrand> getBrandWithGroupById(@RequestParam Long brandId)
    {
        return ResponseEntity.ok(brandService.getBrandWithGroupById(brandId));
    }


    @GetMapping("/getBrandList")
    public ResponseEntity<ApiResponseBrand> getBrandList(@RequestParam List<Long> brandId)
    {
        return ResponseEntity.ok(brandService.getBrandList(brandId));
    }
    



}
