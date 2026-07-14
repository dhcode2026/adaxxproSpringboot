package com.adz.adzimpression.controller;


import com.adz.adzimpression.payload.crmaudience.ApiRequestCRMAudience;
import com.adz.adzimpression.payload.crmaudience.ApiResponseCRMAudience;
import com.adz.adzimpression.service.crmaudience.CRMAudienceService;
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
@RequestMapping("/CRMAudience")
@RequiredArgsConstructor
public class CRMAudienceController {

    private final CRMAudienceService crmAudienceService;

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getCRMAudience")
    public ResponseEntity<ApiResponseCRMAudience> getCRMAudience()
    {
       return ResponseEntity.status(HttpStatus.OK).body(crmAudienceService.getCRMAudience());
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "((hasRole('ALL_BRAND')or@brandAccess.check(#brandId)) and hasAnyRole('READ_WRITE'))"
    )
    @PostMapping("/createCRMAudience")
    public ResponseEntity<ApiResponseCRMAudience> createCRMAudience(@RequestParam Long brandId, @RequestBody ApiRequestCRMAudience apiRequestCRMAudience, HttpServletRequest header)
    {
       return ResponseEntity.status(HttpStatus.CREATED).body(crmAudienceService.createCRMAudience(brandId,apiRequestCRMAudience,header));
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') or hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getCRMAudienceById/{CRMAudienceId}")
    public ResponseEntity<ApiResponseCRMAudience> getCRMAudienceById(@PathVariable long CRMAudienceId)
    {
        return ResponseEntity.status(HttpStatus.OK).body(crmAudienceService.getCRMAudienceById(CRMAudienceId));
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') or hasAnyRole('READ_WRITE'))"
    )
    @PutMapping("/updateCRMAudienceById/{CRMAudienceId}")
    public ResponseEntity<ApiResponseCRMAudience> updateCRMAudienceById(@PathVariable Long CRMAudienceId,@RequestBody ApiRequestCRMAudience apiRequestCRMAudience,HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.OK).body(crmAudienceService.updateCRMAudienceById(CRMAudienceId,apiRequestCRMAudience,header));
    }

    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @DeleteMapping("/deleteCRMAudienceById/{CRMAudienceId}")
    public ResponseEntity<ApiResponseCRMAudience> deleteCRMAudienceById(@PathVariable Long CRMAudienceId,HttpServletRequest header)
    {
       return ResponseEntity.status(HttpStatus.OK).body(crmAudienceService.deleteCRMAudienceById(CRMAudienceId,header));
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getBYDateRange")
    public ResponseEntity<ApiResponseCRMAudience> getBYDateRange(
            @RequestParam Long brandId,
            @RequestParam(name = "range",required = false)String range,
            @RequestParam(name = "startDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam(name = "endDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate
    )
    {
        return ResponseEntity.status(HttpStatus.OK).body(crmAudienceService.getBYDateRange(brandId,range,startDate,endDate));
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') or hasAnyRole('READ_WRITE'))"
    )
    @PutMapping("/updateStatus/{CRMAudienceId}")
    public ResponseEntity<ApiResponseCRMAudience> updateStatus(@PathVariable Long CRMAudienceId, @RequestParam Integer status,HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.OK).body(crmAudienceService.updateStatus(CRMAudienceId,status,header));
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/searchCRMAudience")
    public ResponseEntity<ApiResponseCRMAudience> searchCRMAudience(@RequestParam String name)
    {
        return ResponseEntity.status(HttpStatus.OK).body(crmAudienceService.searchCRMAudience(name));
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "((hasRole('ALL_BRAND')or@brandAccess.check(#brandId)) and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getCRMAudienceByBrandId")
    public ResponseEntity<ApiResponseCRMAudience> getCRMAudienceByBrandId(@RequestParam Long brandId)
    {
        return ResponseEntity.status(HttpStatus.OK).body(crmAudienceService.getCRMAudienceByBrandId(brandId));
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getStatusNotAchieved")
    public ResponseEntity<ApiResponseCRMAudience> getStatusNotAchieved()
    {
        return ResponseEntity.ok(crmAudienceService.getStatusNotAchieved());
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getStatus")
    public ResponseEntity<ApiResponseCRMAudience> getStatus(@RequestParam Integer status)
    {
        return ResponseEntity.ok(crmAudienceService.getStatus(status));
    }
}
