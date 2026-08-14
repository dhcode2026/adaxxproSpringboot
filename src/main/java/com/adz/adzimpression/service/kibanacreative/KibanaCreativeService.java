package com.adz.adzimpression.service.kibanacreative;

import com.adz.adzimpression.payload.kibanacreative.ApiRequestKibanaCreative;
import jakarta.servlet.http.HttpServletRequest;

public interface KibanaCreativeService {
    Object getKibanaCreative(ApiRequestKibanaCreative request, HttpServletRequest header_request, int page, int size);
}
