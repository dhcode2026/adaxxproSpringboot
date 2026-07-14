package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.conversionmmptype.ApiRequestConversionMmpType;
import com.adz.adzimpression.payload.conversionmmptype.ApiResponseConversionMmpType;
import com.adz.adzimpression.service.conversionmmptype.ConversionMmpTypeService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/conversionMmpType")
@RequiredArgsConstructor
public class ConversionMmpTypeController {

    private final ConversionMmpTypeService conversionMmpTypeService;

    @GetMapping("/getAllConversionMmpType")
    public ResponseEntity<ApiResponseConversionMmpType> getAllConversionMmpType()
    {
        return ResponseEntity.ok(conversionMmpTypeService.getAllConversionMmpType());
    }

    @PostMapping("/createConversionMmpType")
    public ResponseEntity<ApiResponseConversionMmpType> createConversionMmpType(@RequestBody ApiRequestConversionMmpType apiRequestConversionMmpType, HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(conversionMmpTypeService.createConversionMmpType(apiRequestConversionMmpType,header));
    }
}
