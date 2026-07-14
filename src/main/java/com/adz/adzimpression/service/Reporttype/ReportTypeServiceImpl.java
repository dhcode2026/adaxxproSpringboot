package com.adz.adzimpression.service.Reporttype;

import com.adz.adzimpression.model.ReportType;
import com.adz.adzimpression.payload.reporttype.ApiRequestReportType;
import com.adz.adzimpression.payload.reporttype.ApiResponseReportType;
import com.adz.adzimpression.payload.reporttype.ReportTypeData;
import com.adz.adzimpression.payload.reporttype.InformationReportType;
import com.adz.adzimpression.repository.ReportTypeRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ReportTypeServiceImpl  implements ReportTypeService {

    private final ReportTypeRepository reportTypeRepository;
    private final ModelMapper mapper;

    @Override
    public ApiResponseReportType getAllReportType() {
        List<InformationReportType> informationReportTypes=reportTypeRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationReportTypes,"Report Types retrieved successfully.");
    }

    @Override
    public ApiResponseReportType createReportType(ApiRequestReportType apiRequestReportType) {
        ReportType savedReportType=reportTypeRepository.save(mapper.map(apiRequestReportType,ReportType.class));
        return buildResponse(201,Collections.singletonList(mapToInfo(savedReportType)),"Report Type created successfully.");
    }

    private InformationReportType mapToInfo(ReportType reportType)
    {
        return mapper.map(reportType,InformationReportType.class);
    }
    
    private ApiResponseReportType buildResponse(int status, List<InformationReportType> data, String message) {
        return new ApiResponseReportType(status, new ReportTypeData(data==null?Collections.emptyList():data), message);
    }
}
