package com.adz.adzimpression.service.kibanacreative;

import com.adz.adzimpression.payload.kibanacreative.ApiRequestKibanaCreative;
import com.adz.adzimpression.payload.kibanacreative.KibanaCreativeDTO;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface KibanaCreativeService {
    List<?> getKibanaCreative(ApiRequestKibanaCreative request, HttpServletRequest header_request);
}
