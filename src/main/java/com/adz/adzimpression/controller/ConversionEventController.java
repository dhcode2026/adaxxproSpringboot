package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.conversionevent.ApiRequestConversionEvent;
import com.adz.adzimpression.payload.conversionevent.ApiResponseConversionEvent;
import com.adz.adzimpression.service.conversionevent.ConversionEventService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/conversionEvent")
@RequiredArgsConstructor
public class ConversionEventController {

    private final ConversionEventService conversionEventService;

    @PostMapping("/getAllConversionEvent")
    public ResponseEntity<ApiResponseConversionEvent> getAllConversionEvent(@RequestBody ApiRequestConversionEvent request,HttpServletRequest header)
    {
        return ResponseEntity.ok(conversionEventService.getAllConversionEvent(request,header));
    }

    @PostMapping("/createConversionEvent")
    public ResponseEntity<ApiResponseConversionEvent> createConversionEvent(@RequestBody ApiRequestConversionEvent request, HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(conversionEventService.createConversionEvent(request,header));
    }

    @GetMapping("/getConversionEventById/{conversionEventId}")
    public ResponseEntity<ApiResponseConversionEvent> getConversionEventById(@PathVariable Long conversionEventId)
    {
        return ResponseEntity.ok(conversionEventService.getConversionEventById(conversionEventId));
    }

    @PutMapping("/updateConversionEventById/{conversionEventId}")
    public ResponseEntity<ApiResponseConversionEvent> updateConversionEventById(@PathVariable Long conversionEventId,@RequestBody ApiRequestConversionEvent request,HttpServletRequest header)
    {
        return ResponseEntity.ok(conversionEventService.updateConversionEventById(conversionEventId,request,header));
    }

     @DeleteMapping("/deleteConversionEventById/{conversionEventId}")
    public ResponseEntity<ApiResponseConversionEvent> deleteConversionEventById(@PathVariable Long conversionEventId,HttpServletRequest header)
    {
      return ResponseEntity.ok(conversionEventService.deleteConversionEventById(conversionEventId,header));

    }
}
