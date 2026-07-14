package com.adz.adzimpression.service.macro;

import com.adz.adzimpression.model.Macro;
import com.adz.adzimpression.payload.macro.MacroData;
import com.adz.adzimpression.payload.macro.InformationMacro;
import com.adz.adzimpression.payload.macro.ApiRequestMacro;
import com.adz.adzimpression.payload.macro.ApiResponseMacro;
import com.adz.adzimpression.repository.MacroRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MacroServiceImpl implements MacroService {

     private final ModelMapper modelMapper;
    private final MacroRepository macroRepository;
    private final AuditLogServiceImpl auditLogService;

    private ApiResponseMacro buildResponse(int status, List<InformationMacro> data, String message)
    {
        return new ApiResponseMacro(status,new MacroData(data==null? Collections.emptyList():data),message);
    }

    @Override
    public ApiResponseMacro createMacro(ApiRequestMacro requestMacro, HttpServletRequest header) {
        Macro conversionMmpType=modelMapper.map(requestMacro,Macro.class);
        Macro savedMacro=macroRepository.save(conversionMmpType);
        auditLogService.auditlogsave("Macro",savedMacro.getMacroId(), Long.valueOf(header.getHeader("userId")),"Created",requestMacro);
        return buildResponse(201, List.of(mapToInfo(savedMacro)),"Macro saved successfully");
    }

    @Override
    public ApiResponseMacro getAllMacro() {

        List<InformationMacro> informationMacros=macroRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationMacros,"Macro data fetched successfully");
    }

    private InformationMacro mapToInfo(Macro macro) {
         return   modelMapper.map(macro, InformationMacro.class);
    }
}
