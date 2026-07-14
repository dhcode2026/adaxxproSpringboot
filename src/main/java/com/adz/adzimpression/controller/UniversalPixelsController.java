package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.universalpixels.ApiRequestUniversalPixels;
import com.adz.adzimpression.payload.universalpixels.ApiResponseUniversalPixels;
import com.adz.adzimpression.service.universalpixels.UniversalPixelsService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/UniversalPixels")
@RequiredArgsConstructor
public class UniversalPixelsController {

    private final UniversalPixelsService universalPixelsService;



    @GetMapping("/getAllUniversalPixels")
    public ResponseEntity<ApiResponseUniversalPixels> getAllUniversalPixels() {

        return ResponseEntity.ok(universalPixelsService.getAllUniversalPixels());
    }


    @PostMapping("/createUniversalPixels")
    public ResponseEntity<ApiResponseUniversalPixels> createUniversalPixels(@RequestParam Long brandId, @RequestBody ApiRequestUniversalPixels apiRequestUniversalPixels, HttpServletRequest header)
    {
        return ResponseEntity.status(201).body(universalPixelsService.createUniversalPixels(brandId,apiRequestUniversalPixels,header));
    }


    @GetMapping("/getUniversalPixelsById/{universalPixelsId}")
    public ResponseEntity<ApiResponseUniversalPixels> getUniversalPixelsById(@PathVariable Long universalPixelsId)
    {
        return ResponseEntity.ok(universalPixelsService.getUniversalPixelsById(universalPixelsId));
    }


    @PutMapping("/updateUniversalPixelsById/{universalPixelsId}")
    public ResponseEntity<ApiResponseUniversalPixels> updateUniversalPixelsById(@PathVariable Long universalPixelsId,@RequestBody ApiRequestUniversalPixels apiRequestUniversalPixels, HttpServletRequest header)
    {
        return ResponseEntity.ok(universalPixelsService.updateUniversalPixelsById(universalPixelsId,apiRequestUniversalPixels,header));
    }

    @DeleteMapping("/deleteUniversalPixelsById/{universalPixelsId}")
    public ResponseEntity<ApiResponseUniversalPixels> deleteUniversalPixelsById(@PathVariable Long universalPixelsId, HttpServletRequest header)
    {
        return ResponseEntity.ok(universalPixelsService.deleteUniversalPixelsById(universalPixelsId,header));
    }


    @GetMapping("/getStatus")
    public ResponseEntity<ApiResponseUniversalPixels>  getStatus(@RequestParam Long status)
    {
        return ResponseEntity.ok(universalPixelsService.getStatus(status));
    }


    @PutMapping("/updateStatus/{universalPixelsId}")
    public ResponseEntity<ApiResponseUniversalPixels> updateStatus(@PathVariable Long universalPixelsId,@RequestParam Integer status, HttpServletRequest header)
    {
        return ResponseEntity.ok(universalPixelsService.updateStatus(universalPixelsId,status,header));
    }


    @GetMapping("/getBYDateRange")
    public ResponseEntity<ApiResponseUniversalPixels> getBYDateRange(
            @RequestParam Long brandId,
            @RequestParam(name = "range",required = false) String range,
            @RequestParam(name = "startDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam(name = "endDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate
    )
    {
        return ResponseEntity.status(HttpStatus.OK).body(universalPixelsService.getBYDateRange(brandId,range,startDate,endDate));
    }

    @GetMapping("/getUniversalPixelsByBrandId")
    public ResponseEntity<ApiResponseUniversalPixels> getUniversalPixelsByBrandId(@RequestParam Long brandId)
    {
        return ResponseEntity.status(HttpStatus.OK).body(universalPixelsService.getUniversalPixelsByBrandId(brandId));
    }


    @GetMapping("/getStatusNotAchieved")
    public ResponseEntity<ApiResponseUniversalPixels> getStatusNotAchieved()
    {
        return ResponseEntity.ok(universalPixelsService.getStatusNotAchieved());
    }
}
