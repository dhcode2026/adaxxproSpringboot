package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.audience.ApiRequestAudience;
import com.adz.adzimpression.payload.audience.ApiResponseAudience;
import com.adz.adzimpression.service.audience.AudienceService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.Date;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/audience")
@AllArgsConstructor
public class AudienceController {

    private AudienceService audienceService;


    @GetMapping("/getAllAudience")
    public ResponseEntity<ApiResponseAudience> getAllAudience()
    {
        return ResponseEntity.status(HttpStatus.OK).body(audienceService.getAllAudience());
    }


    @PostMapping("/createAudience")
    public ResponseEntity<ApiResponseAudience> createAudience(@RequestParam Long brandId, @RequestBody ApiRequestAudience apiRequestAudience, HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(audienceService.createAudience(brandId,apiRequestAudience,header));
    }


    @GetMapping("/getAudienceById/{audienceId}")
    public ResponseEntity<ApiResponseAudience> getAudienceById(@PathVariable Long audienceId)
    {
       return ResponseEntity.status(HttpStatus.OK).body(audienceService.getAudienceById(audienceId));
    }


    @PutMapping("/updateAudienceById/{audienceId}")
    public ResponseEntity<ApiResponseAudience> updateAudienceById(@PathVariable Long audienceId,@RequestBody ApiRequestAudience apiRequestAudience,HttpServletRequest header)
    {
       return ResponseEntity.status(HttpStatus.OK).body(audienceService.updateAudienceById(audienceId,apiRequestAudience,header));
    }

    @DeleteMapping("/deleteAudienceById/{audienceId}")
    public ResponseEntity<ApiResponseAudience> deleteAudienceById(@PathVariable Long audienceId,HttpServletRequest header)
    {
       return ResponseEntity.status(HttpStatus.OK).body(audienceService.deleteAudienceById(audienceId,header));
    }



    @PutMapping("/updateStatus/{audienceId}")
    public ResponseEntity<ApiResponseAudience> updateStatus(@PathVariable Long audienceId,@RequestParam Integer status,HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.OK).body(audienceService.updateStatus(audienceId,status,header));
    }


    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getStatus")
    public ResponseEntity<ApiResponseAudience> getStatus(@RequestParam Integer status)
    {
       return  ResponseEntity.status(HttpStatus.OK).body(audienceService.getStatus(status));
    }


    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getBYDateRange")
    public ResponseEntity<ApiResponseAudience> getBYDateRange(
            @RequestParam Long brandId,
            @RequestParam(name = "range",required = false) String range,
            @RequestParam(name = "startDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam(name = "endDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate
    )
    {
       return ResponseEntity.status(HttpStatus.OK).body(audienceService.getBYDateRange(brandId,range,startDate,endDate));
    }


    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/searchAudience")
    public ResponseEntity<ApiResponseAudience> searchAudience(@RequestParam String name)
    {
      return ResponseEntity.status(HttpStatus.OK).body(audienceService.searchAudience(name));
    }


    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "((hasRole('ALL_BRAND')or@brandAccess.check(#brandId)) and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getAudienceByBrandId")
    public ResponseEntity<ApiResponseAudience> getAudienceByBrandId(@RequestParam Long brandId)
    {
        return ResponseEntity.status(HttpStatus.OK).body(audienceService.getAudienceByBrandId(brandId));
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getStatusNotAchieved")
    public ResponseEntity<ApiResponseAudience> getStatusNotAchieved()
    {
        return ResponseEntity.ok(audienceService.getStatusNotAchieved());
    }
}

