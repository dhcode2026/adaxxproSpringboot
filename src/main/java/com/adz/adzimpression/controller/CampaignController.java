package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.Campaign.*;
import com.adz.adzimpression.payload.Campaign.log.ApiRequestPostBackConversion;
import com.adz.adzimpression.payload.UpdateStatusRequest;
import com.adz.adzimpression.service.campaign.CampaignApiRequest;
import com.adz.adzimpression.service.campaign.CampaignService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/campaign")
@AllArgsConstructor
public class CampaignController {

    private  CampaignService campaignService;


    @GetMapping("/getAllCampaign")
    public ResponseEntity<?>  getAllCampaign(HttpServletRequest request)
    {
        return ResponseEntity.ok(campaignService.getAllCampaign(request));
    }


    @PostMapping("/getAllCampaignWithDate")
    public ResponseEntity<?>  getAllCampaignWithDate(@RequestBody CampaignApiRequest campaignApiRequest,HttpServletRequest request,@RequestParam int page, @RequestParam int size)
    {
        return ResponseEntity.ok(campaignService.getAllCampaignWithDate(campaignApiRequest,request,page,size));
    }


    @PostMapping("/createCampaign")
    public ResponseEntity<?>   createCampaign(@RequestBody ApiRequestCampaign apiRequestCampaign,HttpServletRequest request)
    {
        return ResponseEntity.ok(campaignService.createCampaign(apiRequestCampaign,request));
    }



    @GetMapping("/getCampaignById/{id}")
    public ResponseEntity<ApiResponseCampaign> getCampaignById(@PathVariable Long id,HttpServletRequest request)
    {
        return ResponseEntity.ok(campaignService.getCampaignById(id,request));
    }


    @PutMapping("/updateCampaignById/{id}")
    public ResponseEntity<ApiResponseCampaign> updateCampaignById(@PathVariable Long id, @RequestBody ApiRequestCampaign apiRequestCampaign,HttpServletRequest request)
    {
        return ResponseEntity.ok(campaignService.updateCampaignById(id,apiRequestCampaign,request));
    }


    @PutMapping("/updateStatus")
    public ResponseEntity<?> updateStatus(@RequestBody UpdateStatusRequest request, HttpServletRequest httpServletRequest)
    {
        return ResponseEntity.ok(campaignService.updateStatus(request,httpServletRequest));
    }



    @DeleteMapping("/deleteCampaignById/{id}")
    public ResponseEntity<ApiResponseCampaign> deleteCampaignById(@PathVariable Long id,HttpServletRequest header)
    {
        return ResponseEntity.ok(campaignService.deleteCampaignById(id,header));
    }

    @PostMapping("/getPostBackConversion")
    public  ResponseEntity<?> getPostBackConversion(@RequestBody ApiRequestPostBackConversion apiRequestPostBackConversion, HttpServletRequest httpServletRequest,@RequestParam int page, @RequestParam int size)
    {
        return ResponseEntity.ok(campaignService.getPostBackConversion(apiRequestPostBackConversion,httpServletRequest,page,size));
    }
}