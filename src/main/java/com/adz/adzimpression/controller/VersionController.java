package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.version.ApiRequestVersion;
import com.adz.adzimpression.payload.version.ApiResponseVersion;
import com.adz.adzimpression.service.version.VersionService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/version")
@RequiredArgsConstructor
public class VersionController {

    private final VersionService versionService;

    @GetMapping("/getAllVersion")
    public ResponseEntity<ApiResponseVersion>  getAllVersion()
    {
       return ResponseEntity.ok(versionService.getAllVersion());
    }

    @PostMapping("/createVersion")
    public ResponseEntity<ApiResponseVersion> createVersion(@RequestParam Long deviceId, @RequestBody ApiRequestVersion apiRequestVersion, HttpServletRequest header)
    {
        return  ResponseEntity.status(HttpStatus.CREATED).body(versionService.createVersion(deviceId,apiRequestVersion,header));
    }

    @GetMapping("/getVersionById/{versionId}")
    public ResponseEntity<ApiResponseVersion> getVersionById(@PathVariable Long versionId)
    {
       return  ResponseEntity.ok(versionService.getVersionById(versionId));
    }

    @PutMapping("/updateVersionById/{versionId}")
    public ResponseEntity<ApiResponseVersion> updateVersionById(@PathVariable Long versionId,@RequestBody ApiRequestVersion apiRequestVersion,HttpServletRequest header)
    {
        return   ResponseEntity.ok(versionService.updateVersionById(versionId,apiRequestVersion,header));
    }

    @DeleteMapping("/deleteVersionById/{versionId}")
    public ResponseEntity<ApiResponseVersion> deleteVersionById(@PathVariable Long versionId,HttpServletRequest header)
    {
       return  ResponseEntity.ok(versionService.deleteVersionById(versionId,header));
    }

}
