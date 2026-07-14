package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.UpdateStatusRequest;
import com.adz.adzimpression.payload.creatives.ApiRequestCreatives;
import com.adz.adzimpression.payload.creatives.ApiResponseCreatives;
import com.adz.adzimpression.payload.linkedcampaigndetails.ApiResponseLinkedCampaignDetails;
import com.adz.adzimpression.payload.linkedcampaigndetails.LinkedCampaignDetails;
import com.adz.adzimpression.payload.linktocampaign.ApiRequestLinkToCampaign;
import com.adz.adzimpression.service.creatives.CreativesService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/creatives")
@AllArgsConstructor
public class CreativesController {

    private  CreativesService creativesService;


    @GetMapping("/getAllCreatives")
    public ResponseEntity<ApiResponseCreatives> getAllCreatives(HttpServletRequest httpServletRequest)
    {
        return ResponseEntity.ok(creativesService.getAllCreatives(httpServletRequest));
    }


    @PostMapping("/createCreatives")
    public ResponseEntity<ApiResponseCreatives> createCreatives(@RequestBody ApiRequestCreatives apiRequestCreatives, @RequestParam Long brandId, HttpServletRequest httpServletRequest)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(creativesService.createCreatives(apiRequestCreatives,brandId,httpServletRequest));
    }


    @PostMapping("/linkToCampaign")
    public ResponseEntity<String>  linkToCampaign(@RequestBody ApiRequestLinkToCampaign apiRequestLinkToCampaign,HttpServletRequest header)
    {
        return ResponseEntity.ok(creativesService.linkToCampaign(apiRequestLinkToCampaign,header));
    }


    @GetMapping("/getCreativesById/{creativesId}")
    public ResponseEntity<ApiResponseCreatives> getCreativesById(@PathVariable Long creativesId)
    {
        return ResponseEntity.ok(creativesService.getCreativesById(creativesId));
    }


    @PutMapping("/updateCreativesById/{creativesId}")
    public ResponseEntity<ApiResponseCreatives> updateCreativesById(@PathVariable Long creativesId,@RequestBody ApiRequestCreatives apiRequestCreatives,HttpServletRequest header)
    {
        return ResponseEntity.ok(creativesService.updateCreativesById(creativesId,apiRequestCreatives,header));
    }


    @GetMapping("/getCreativesByBrandId")
    public ResponseEntity<ApiResponseCreatives> getCreativesByBrandId(@RequestParam Long brandId)
    {
        return ResponseEntity.ok(creativesService.getCreativesByBrandId(brandId));
    }


    @PutMapping("/updateStatus")
    public ResponseEntity<ApiResponseCreatives> updateStatus(@RequestBody UpdateStatusRequest request)
    {
        return ResponseEntity.ok(creativesService.updateStatus(request));

    }

    @GetMapping("/filterCreatives")
    public ResponseEntity<ApiResponseCreatives> filterCreatives(@RequestParam(required = false) String status, @RequestParam(required = false) String type, @RequestParam(required = false) LocalDateTime startDate, @RequestParam(required = false) LocalDateTime endDate,@RequestParam Long brandId)
    {
      return ResponseEntity.ok(creativesService.filterCreatives(status,type,startDate,endDate,brandId));
    }


    @GetMapping("/getLinkedCampaignDetails")
    public ResponseEntity<ApiResponseLinkedCampaignDetails> getLinkedCampaignDetails(@RequestParam Long creativesId)
    {
        return ResponseEntity.ok(creativesService.getLinkedCampaignDetails(creativesId));
    }


    @GetMapping("/unlinkToCampaign")
    public ResponseEntity<String> unlinkToCampaign(@RequestParam Long creativesId, @RequestParam List<Long> campaignId,HttpServletRequest header)
    {
        return ResponseEntity.ok(creativesService.unlinkToCampaign(creativesId,campaignId,header));
    }
}
