package com.adz.adzimpression.service.version;

import com.adz.adzimpression.payload.version.ApiRequestVersion;
import com.adz.adzimpression.payload.version.ApiResponseVersion;
import jakarta.servlet.http.HttpServletRequest;

public interface VersionService {

    ApiResponseVersion getAllVersion();

    ApiResponseVersion createVersion(Long deviceId, ApiRequestVersion apiRequestVersion, HttpServletRequest header);

    ApiResponseVersion getVersionById(Long versionId);

    ApiResponseVersion updateVersionById(Long versionId, ApiRequestVersion apiRequestVersion,HttpServletRequest header);

    ApiResponseVersion deleteVersionById(Long versionId,HttpServletRequest header);
}
