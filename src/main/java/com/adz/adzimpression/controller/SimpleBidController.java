package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.simplebid.ApiRequestSimpleBid;
import com.adz.adzimpression.payload.simplebid.ApiResponseSimpleBid;
import com.adz.adzimpression.service.simplebid.SimpleBidService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/simpleBid")
@RequiredArgsConstructor
public class SimpleBidController {

    private final SimpleBidService simpleBidService;

    @GetMapping("/getAllSimpleBid")
    public ResponseEntity<ApiResponseSimpleBid> getAllSimpleBid()
    {
        return ResponseEntity.status(HttpStatus.OK).body(simpleBidService.getAllSimpleBid());
    }

    @PostMapping("/createSimpleBid")
    public ResponseEntity<ApiResponseSimpleBid> createSimpleBid(@RequestBody ApiRequestSimpleBid apiRequestSimpleBid, HttpServletRequest header)
    {
        return  ResponseEntity.status(HttpStatus.CREATED).body(simpleBidService.createSimpleBid(apiRequestSimpleBid,header));
    }

    @GetMapping("/getSimpleBidById/{simpleBidId}")
    public ResponseEntity<ApiResponseSimpleBid> getSimpleBidById(@PathVariable Long simpleBidId)
    {
       return  ResponseEntity.status(HttpStatus.OK).body(simpleBidService.getSimpleBidById(simpleBidId));
    }

    @PutMapping("/updateSimpleBidById/{simpleBidId}")
    public ResponseEntity<ApiResponseSimpleBid> updateSimpleBidById(@PathVariable Long simpleBidId,@RequestBody ApiRequestSimpleBid apiRequestSimpleBid, HttpServletRequest header)
    {
       return ResponseEntity.status(HttpStatus.OK).body(simpleBidService.updateSimpleBidById(simpleBidId,apiRequestSimpleBid,header));
    }

    @DeleteMapping("/deleteSimpleBidById/{simpleBidId}")
    public ResponseEntity<ApiResponseSimpleBid> deleteSimpleBidById(@PathVariable Long simpleBidId, HttpServletRequest header)
    {
        return  ResponseEntity.status(HttpStatus.OK).body(simpleBidService.deleteSimpleBidById(simpleBidId,header));
    }
}
