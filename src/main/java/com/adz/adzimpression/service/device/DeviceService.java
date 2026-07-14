package com.adz.adzimpression.service.device;

import com.adz.adzimpression.payload.device.ApiRequestDevice;
import com.adz.adzimpression.payload.device.ApiResponseDevice;
import jakarta.servlet.http.HttpServletRequest;

public interface DeviceService {
    ApiResponseDevice getAllDevice();

    ApiResponseDevice createDevice(ApiRequestDevice apiRequestDevice, HttpServletRequest header);

    ApiResponseDevice getDeviceById(Long deviceId);

    ApiResponseDevice updateDeviceById(Long deviceId, ApiRequestDevice apiRequestDevice,HttpServletRequest header);

    ApiResponseDevice deleteDeviceById(Long deviceId,HttpServletRequest header);
}
