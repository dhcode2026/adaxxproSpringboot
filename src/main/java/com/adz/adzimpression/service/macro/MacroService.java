package com.adz.adzimpression.service.macro;

import com.adz.adzimpression.payload.macro.ApiRequestMacro;
import com.adz.adzimpression.payload.macro.ApiResponseMacro;
import jakarta.servlet.http.HttpServletRequest;

public interface MacroService {
    ApiResponseMacro createMacro(ApiRequestMacro requestMacro, HttpServletRequest header);

    ApiResponseMacro getAllMacro();
}
