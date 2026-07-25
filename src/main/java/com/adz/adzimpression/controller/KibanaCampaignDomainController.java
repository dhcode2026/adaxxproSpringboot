package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.kibanacampaigndomain.ApiRequestKibanaCampaignDomain;
import com.adz.adzimpression.payload.kibanacampaigndomain.ApiResponseKibanaCampaignDomain;
import com.adz.adzimpression.service.kibanacampaigndomain.KibanaCampaignDomainService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/kibanaCampaignDomain")
@RequiredArgsConstructor
public class KibanaCampaignDomainController {

    private final KibanaCampaignDomainService kibanaCampaignDomainService;

    @PostMapping("/getAllKibanaCampaignDomain")
    public ResponseEntity<ApiResponseKibanaCampaignDomain> getAllKibanaCampaignDomain(@RequestBody ApiRequestKibanaCampaignDomain apiRequestKibanaCampaignDomain, HttpServletRequest request,@RequestParam int size, @RequestParam int page)
    {
        return ResponseEntity.ok(kibanaCampaignDomainService.getAllKibanaCampaignDomain(apiRequestKibanaCampaignDomain,request,page,size));
    }
}
