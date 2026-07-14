package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.universal.ApiRequestUniversal;
import com.adz.adzimpression.payload.universal.ApiResponseUniversal;
import com.adz.adzimpression.service.universal.UniversalService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/universal")
@AllArgsConstructor
public class UniversalController {

    private  UniversalService universalService;

    @GetMapping("/getUniversal")
    public ResponseEntity<ApiResponseUniversal> getUniversal(){
      return ResponseEntity.ok(universalService.getUniversal());
    }

    @GetMapping("/getUniversalById/{universalId}")
    public ResponseEntity<ApiResponseUniversal> getUniversalById(@PathVariable Long universalId){
       return  ResponseEntity.ok(universalService.getUniversalById(universalId));
    }

    @PostMapping("/createUniversal")
    public ResponseEntity<ApiResponseUniversal> createUniversal(@RequestBody ApiRequestUniversal apiRequestUniversal, HttpServletRequest header){
       return ResponseEntity.status(HttpStatus.CREATED).body(universalService.createUniversal(apiRequestUniversal,header));
    }

    @PutMapping("/updateStatus/{universalId}")
    public ResponseEntity<ApiResponseUniversal> updateStatus(@PathVariable Long universalId, @RequestParam Integer status,HttpServletRequest header){
        return  ResponseEntity.ok(universalService.updateStatus(universalId, status,header));
    }

    @PutMapping("updateUniversalById/{universalId}")
    public ResponseEntity<ApiResponseUniversal> updateUniversalById(@PathVariable Long universalId,@RequestBody ApiRequestUniversal apiRequestUniversal,HttpServletRequest header){
        return ResponseEntity.ok(universalService.updateUniversal(universalId, apiRequestUniversal,header));
    }

    @GetMapping("/getByRange")
    public ResponseEntity<ApiResponseUniversal> getByRange(
            @RequestParam(name = "range",required = false) String range,
            @RequestParam(name = "startDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam(name = "endDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate
    )
    {
      return ResponseEntity.ok(universalService.getDateFilter(range,startDate,endDate));
    }

    @DeleteMapping("/deleteUniversal/{universalId}")
    public ResponseEntity<ApiResponseUniversal> deleteUniversalById(@PathVariable Long universalId,HttpServletRequest header){
        return ResponseEntity.ok(universalService.deleteUniversal(universalId,header));
    }

    @GetMapping("/getStatus")
    public ResponseEntity<ApiResponseUniversal> getStatus(@RequestParam Integer status){
        return  ResponseEntity.ok(universalService.getStatus(status));
    }

    @GetMapping("/searchUniversal")
    public ResponseEntity<ApiResponseUniversal> searchUniversal(@RequestParam String universalName){
        return  ResponseEntity.ok(universalService.searchUniversal(universalName));
    }


}
