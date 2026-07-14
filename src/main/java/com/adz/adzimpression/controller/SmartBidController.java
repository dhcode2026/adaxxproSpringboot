package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.smartbid.ApiRequestSmartBid;
import com.adz.adzimpression.payload.smartbid.ApiResponseSmartBid;
import com.adz.adzimpression.service.smartbid.SmartBidService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/smartBid")
@RequiredArgsConstructor
public class SmartBidController {

    @Autowired
    private final SmartBidService smartBidService;

    @GetMapping("getAllSmartBid")
    public ResponseEntity<ApiResponseSmartBid> getAllSmartBid()
    {
        ApiResponseSmartBid apiResponseSmartBid=smartBidService.getAllSmartBid();
        return new ResponseEntity<>(apiResponseSmartBid, HttpStatus.OK);
    }

    @PostMapping("/createSmartBid")
    public ResponseEntity<ApiResponseSmartBid> createSmartBid(@RequestBody ApiRequestSmartBid apiRequestSmartBid, HttpServletRequest header)
    {
        ApiResponseSmartBid apiResponseSmartBid=smartBidService.createSmartBid(apiRequestSmartBid,header);
        return new ResponseEntity<>(apiResponseSmartBid,HttpStatus.CREATED);
    }

    @GetMapping("/getSmartBidById/{smartBidId}")
    public ResponseEntity<ApiResponseSmartBid> getSmartBidById(@PathVariable Long smartBidId)
    {
        ApiResponseSmartBid apiResponseSmartBid=smartBidService.getSmartBidById(smartBidId);
        return new ResponseEntity<>(apiResponseSmartBid, HttpStatus.OK);
    }

    @PutMapping("/updateSmartBidById/{smartBidId}")
    public ResponseEntity<ApiResponseSmartBid> updateSmartBidById(@PathVariable Long smartBidId,@RequestBody ApiRequestSmartBid apiRequestSmartBid,HttpServletRequest header)
    {
        ApiResponseSmartBid apiResponseSmartBid=smartBidService.updateSmartBidById(smartBidId,apiRequestSmartBid,header);
        return new ResponseEntity<>(apiResponseSmartBid, HttpStatus.OK);
    }

    @DeleteMapping("/deleteSmartBidById/{smartBidId}")
    public ResponseEntity<ApiResponseSmartBid>  deleteSmartBidById(@PathVariable Long smartBidId,HttpServletRequest header)
    {
        ApiResponseSmartBid apiResponseSmartBid=smartBidService.deleteSmartBidById(smartBidId,header);
        return new ResponseEntity<>(apiResponseSmartBid, HttpStatus.OK);
    }
}
