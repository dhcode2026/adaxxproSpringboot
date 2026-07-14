package com.adz.adzimpression.service.mobilecarriers;

import com.adz.adzimpression.model.MobileCarriers;
import com.adz.adzimpression.payload.mobilecarriers.ApiRequestMobileCarriers;
import com.adz.adzimpression.payload.mobilecarriers.ApiResponseMobileCarriers;
import com.adz.adzimpression.payload.mobilecarriers.MobileCarriersData;
import com.adz.adzimpression.payload.mobilecarriers.InformationMobileCarriers;
import com.adz.adzimpression.repository.MobileCarriersRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import java.util.List;
@Service
@RequiredArgsConstructor

public class MobileCarriersServiceImpl implements MobileCarriersService {

    private final MobileCarriersRepository mobileCarriersRepository;
    private final ModelMapper mapper;
    private  final AuditLogServiceImpl auditLogService;
   
    @Override
    public ApiResponseMobileCarriers getAllMobileCarriers() {

        List<InformationMobileCarriers> informationMobileCarriers=mobileCarriersRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationMobileCarriers,"Mobile Carriers retrieved successfully.");
    }


    public ApiResponseMobileCarriers createMobileCarrier(ApiRequestMobileCarriers apiRequestMobileCarriers, HttpServletRequest header) {
        MobileCarriers savedMobileCarrier=mobileCarriersRepository.save(mapper.map(apiRequestMobileCarriers,MobileCarriers.class));
        auditLogService.auditlogsave("MobileCarriers",savedMobileCarrier.getCarrierId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestMobileCarriers);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedMobileCarrier)),"Mobile Carrier created successfully.");
    }

    private InformationMobileCarriers mapToInfo(MobileCarriers mobileCarriers)
    {
        return mapper.map(mobileCarriers,InformationMobileCarriers.class);
    }
private ApiResponseMobileCarriers buildResponse(int status, List<InformationMobileCarriers> data, String message) {
        return new ApiResponseMobileCarriers(status, new MobileCarriersData(data==null?Collections.emptyList():data), message);
    }

}
