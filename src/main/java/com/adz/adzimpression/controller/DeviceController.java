package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.device.ApiRequestDevice;
import com.adz.adzimpression.payload.device.ApiResponseDevice;
import com.adz.adzimpression.service.device.DeviceService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/device")
@RequiredArgsConstructor
public class DeviceController {

    private final DeviceService deviceService;

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @GetMapping("/getAllDevice")
    public ResponseEntity<ApiResponseDevice> getAllDevice()
    {
       return  ResponseEntity.status(HttpStatus.OK).body(deviceService.getAllDevice());
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @PostMapping("/createDevice")
    public ResponseEntity<ApiResponseDevice> createDevice(@RequestBody ApiRequestDevice apiRequestDevice, HttpServletRequest header)
    {
        return   ResponseEntity.status(HttpStatus.CREATED).body(deviceService.createDevice(apiRequestDevice,header));
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @GetMapping("/getDeviceById/{deviceId}")
    public ResponseEntity<ApiResponseDevice> getDeviceById(@PathVariable Long deviceId)
    {
       return  ResponseEntity.status(HttpStatus.OK).body(deviceService.getDeviceById(deviceId));
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @PutMapping("/updateDeviceById/{deviceId}")
    public ResponseEntity<ApiResponseDevice> updateDeviceById(@PathVariable Long deviceId,@RequestBody ApiRequestDevice apiRequestDevice,HttpServletRequest header)
    {
      return ResponseEntity.status(HttpStatus.OK).body(deviceService.updateDeviceById(deviceId,apiRequestDevice,header));
    }

    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @DeleteMapping("/deleteDeviceById/{deviceId}")
    public ResponseEntity<ApiResponseDevice> deleteDeviceById(@PathVariable Long deviceId,HttpServletRequest header)
    {
        return  ResponseEntity.status(HttpStatus.OK).body(deviceService.deleteDeviceById(deviceId,header));
    }
}
