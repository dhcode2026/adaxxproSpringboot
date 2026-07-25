package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.Kibanadevicearchived.ApiRequestKibanaDeviceArchived;
import com.adz.adzimpression.payload.Kibanadevicearchived.ApiResponseKibanadeviceArchived;
import com.adz.adzimpression.payload.kibanacountryarchived.ApiResponseKibanaCountryArchived;
import com.adz.adzimpression.service.Kibanadevice.KibanaDeviceArchivedService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequiredArgsConstructor
@RequestMapping("/KibanaDeviceArchived")
public class KibanaDeviceArchivedController {

    private final KibanaDeviceArchivedService KibanaDeviceArchivedService;

    @PostMapping("/getAllKibanaDeviceArchived")
    public ResponseEntity<ApiResponseKibanadeviceArchived> getAllKibanaDevice(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestBody ApiRequestKibanaDeviceArchived apiRequestKibanaDeviceArchived) {
        return ResponseEntity.ok(
                KibanaDeviceArchivedService.getAllKibanaDevice(
                apiRequestKibanaDeviceArchived,
                        page,
                        size));
    }

}
