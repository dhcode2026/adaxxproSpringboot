package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.conversion.ApiRequestConversion;
import com.adz.adzimpression.payload.conversion.ApiRequestCreateSelectedMacros;
import com.adz.adzimpression.payload.conversion.ApiResponseConversion;
import com.adz.adzimpression.service.conversion.ConversionService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/conversion")
@RequiredArgsConstructor
public class ConversionController {

    private final ConversionService conversionService;

    @GetMapping("/getAllConversion")
    public ResponseEntity<ApiResponseConversion> getAllConversion(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            HttpServletRequest httpServletRequest)
    {
        return  ResponseEntity.ok(conversionService.getAllConversion(page, size,httpServletRequest));
    }


    @PostMapping("/createConversion")
    public ResponseEntity<ApiResponseConversion> createConversion(@RequestBody ApiRequestConversion apiRequestConversion,HttpServletRequest httpServletRequest)
    {
       return  ResponseEntity.status(HttpStatus.CREATED).body(conversionService.createConversion(apiRequestConversion,httpServletRequest));
    }


    @GetMapping("/getConversionById/{conversionId}")
    public ResponseEntity<ApiResponseConversion>  getConversionById(@PathVariable Long conversionId, HttpServletRequest httpServletRequest)
    {
        return ResponseEntity.status(HttpStatus.OK).body(conversionService.getConversionById(conversionId,httpServletRequest));
    }


    @PutMapping("/updateConversionById/{conversionId}")
    public ResponseEntity<ApiResponseConversion> updateConversionById(@PathVariable Long conversionId,@RequestBody ApiRequestConversion apiRequestConversion,HttpServletRequest httpServletRequest)
    {
      return ResponseEntity.status(HttpStatus.OK).body(conversionService.updateConversionById(conversionId,apiRequestConversion,httpServletRequest));
    }


    @DeleteMapping("/deletedConversionById/{conversionId}")
    public ResponseEntity<ApiResponseConversion>  deleteConversionById(@PathVariable Long conversionId,HttpServletRequest httpServletRequest)
    {
       return  ResponseEntity.status(HttpStatus.OK).body(conversionService.deleteConversionById(conversionId,httpServletRequest));
    }


    @PostMapping("/saveSelectedMacros")
    public ResponseEntity<ApiResponseConversion> saveSelectedMacros(@RequestBody ApiRequestCreateSelectedMacros request,HttpServletRequest httpServletRequest)
    {
        return ResponseEntity.ok(conversionService.saveSelectedMacros(request,httpServletRequest));
    }

}
