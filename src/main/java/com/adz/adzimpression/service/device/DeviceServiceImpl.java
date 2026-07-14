package com.adz.adzimpression.service.device;

import com.adz.adzimpression.controller.DeviceController;
import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Device;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.device.ApiRequestDevice;
import com.adz.adzimpression.payload.device.ApiResponseDevice;
import com.adz.adzimpression.payload.device.DeviceData;
import com.adz.adzimpression.payload.device.InformationDevice;
import com.adz.adzimpression.repository.DeviceRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DeviceServiceImpl implements DeviceService {


    private final DeviceRepository deviceRepository;
    private final ModelMapper mapper;
    private final AuditLogServiceImpl auditLogService;


    @Override
    public ApiResponseDevice getAllDevice() {

        List<InformationDevice> informationDevices=deviceRepository.findAllWithVersions()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationDevices,"Devices retrieved successfully.");
    }

    @Override
    public ApiResponseDevice createDevice(ApiRequestDevice apiRequestDevice, HttpServletRequest header) {

        Device device=mapper.map(apiRequestDevice,Device.class);
        Device savedDevice=deviceRepository.save(device);
        auditLogService.auditlogsave("Device",savedDevice.getDeviceId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestDevice);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedDevice)),"Device created successfully.");
    }

    @Override
    public ApiResponseDevice getDeviceById(Long deviceId) {

        Device device = findByIdOrThrow(deviceId);
        return buildResponse(200, Collections.singletonList(mapToInfo(device)), "Device retrieved successfully.");
    }

    @Override
    public ApiResponseDevice updateDeviceById(Long deviceId, ApiRequestDevice apiRequestDevice,HttpServletRequest header) {

        Device  device=findByIdOrThrow(deviceId);
        device.setName(apiRequestDevice.getName());
        Device updatedDevice=deviceRepository.save(device);
        auditLogService.auditlogsave("Device",updatedDevice.getDeviceId(), Long.valueOf(header.getHeader("userId")),"Updated",apiRequestDevice);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedDevice)),"Device updated successfully.");
    }

    @Override
    public ApiResponseDevice deleteDeviceById(Long deviceId,HttpServletRequest header) {

        Device  device=findByIdOrThrow(deviceId);
        deviceRepository.delete(device);
        auditLogService.auditlogsave("Device",deviceId, Long.valueOf(header.getHeader("userId")),"Updated",deviceId);

        return buildResponse(200,Collections.singletonList(mapToInfo(device)),"Device deleted successfully.");
    }

    private InformationDevice mapToInfo(Device device)
    {
        return  mapper.map(device, InformationDevice.class);
    }

    private Device findByIdOrThrow(Long deviceId)
    {
        return deviceRepository.findById(deviceId)
                .orElseThrow(() -> new ResourceNotFoundException( 404, ResourceType.DEVICE,"Device not found"));
    }

    private ApiResponseDevice buildResponse(int statusCode, List<InformationDevice> data, String message)
    {
        return new ApiResponseDevice(statusCode,new DeviceData(data==null?Collections.emptyList():data),message);
    }

}
