package com.adz.adzimpression.service.kibanacreative;

import com.adz.adzimpression.payload.kibanacreative.ApiRequestKibanaCreative;
import com.adz.adzimpression.payload.kibanacreative.KibanaCreativeDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface KibanaCreativeService {
    Page<?> getKibanaCreative(ApiRequestKibanaCreative request, HttpServletRequest header_request, int page, int size);
}
