package com.adz.adzimpression.service.version;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Device;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.model.Version;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.version.ApiRequestVersion;
import com.adz.adzimpression.payload.version.ApiResponseVersion;
import com.adz.adzimpression.payload.version.InformationVersion;
import com.adz.adzimpression.payload.version.VersionData;
import com.adz.adzimpression.repository.DeviceRepository;
import com.adz.adzimpression.repository.VersionRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VersionServiceImpl implements VersionService {


    private final ModelMapper mapper;
    private final DeviceRepository deviceRepository;
    private final VersionRepository versionRepository;
    private  final AuditLogServiceImpl auditLogService;

    @Override
    @Cacheable(value = "version",key = "'ALL'")
    public ApiResponseVersion getAllVersion() {

        List<InformationVersion> informationVersions=versionRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationVersions,"Versions retrieved successfully.");
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "version",allEntries = true),
            @CacheEvict(value = "device",allEntries = true)
    })
    @Transactional
    public ApiResponseVersion createVersion(Long deviceId, ApiRequestVersion apiRequestVersion, HttpServletRequest header)
    {
        Device device=deviceRepository.findById(deviceId)
                .orElseThrow(()->new ResourceNotFoundException(404,ResourceType.DEVICE,"Device not found"));
        Version version=mapper.map(apiRequestVersion,Version.class);
        version.setDevice(device);
        Version savedVersion=versionRepository.save(version);
        auditLogService.auditlogsave("Version",savedVersion.getVersionId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestVersion);
        return buildResponse(201, Collections.singletonList(mapToInfo(savedVersion)),"Version created successfully.");
    }

    @Override
    @Cacheable(value = "version",key = "#versionId")
    public ApiResponseVersion getVersionById(Long versionId) {

        Version version=findByIdOrThrow(versionId);
        return buildResponse(200,Collections.singletonList(mapToInfo(version)),"Version retrieved successfully.");
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "version",allEntries = true),
            @CacheEvict(value = "device",allEntries = true)
    })
    @Transactional
    public ApiResponseVersion updateVersionById(Long versionId, ApiRequestVersion apiRequestVersion,HttpServletRequest header) {

        Version version=findByIdOrThrow(versionId);
        version.setName(apiRequestVersion.getName());
        Version updatedVersion=versionRepository.save(version);
        auditLogService.auditlogsave("Version",updatedVersion.getVersionId(), Long.valueOf(header.getHeader("userId")),"Updated",apiRequestVersion);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedVersion)),"Version updated successfully.");

    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "version",allEntries = true),
            @CacheEvict(value = "device",allEntries = true)
    })
    @Transactional
    public ApiResponseVersion deleteVersionById(Long versionId,HttpServletRequest header) {

        Version version=findByIdOrThrow(versionId);
        versionRepository.delete(version);
        auditLogService.auditlogsave("Version",versionId, Long.valueOf(header.getHeader("userId")),"Deleted",versionId);
        return buildResponse(200,Collections.singletonList(mapToInfo(version)),"Version deleted successfully.");
    }

    private InformationVersion mapToInfo(Version version)
    {
        return  mapper.map(version, InformationVersion.class);
    }

    private Version findByIdOrThrow(Long versionId) {
        return versionRepository.findById(versionId)
                .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.VERSION, "Version not found"));
    }

    private ApiResponseVersion buildResponse(int statusCode, List<InformationVersion> data, String message) {
        return new ApiResponseVersion(statusCode, new VersionData(data==null?Collections.emptyList():data), message);
    }

}
