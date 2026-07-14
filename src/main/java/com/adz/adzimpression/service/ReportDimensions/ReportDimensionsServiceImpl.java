package com.adz.adzimpression.service.ReportDimensions;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.ReportDimensions;
import com.adz.adzimpression.payload.reportdimensions.ApiRequestReportDimensions;
import com.adz.adzimpression.payload.reportdimensions.ApiResponseReportDimensions;
import com.adz.adzimpression.payload.reportdimensions.ReportDimensionsData;
import com.adz.adzimpression.payload.reportdimensions.InformationReportDimensions;
import com.adz.adzimpression.repository.ReportDimensionsRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;
import com.adz.adzimpression.model.ReportType;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.repository.ReportTypeRepository;

@Service
@RequiredArgsConstructor
public class ReportDimensionsServiceImpl implements ReportDimensionsService {

    private final ReportDimensionsRepository reportDimensionsRepository;
    private final ReportTypeRepository reportTypeRepository;
    private final ModelMapper mapper;

    @Override
    public ApiResponseReportDimensions getAllReportDimensions() {
        List<InformationReportDimensions> informationReportDimensions = reportDimensionsRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200, informationReportDimensions, "Report Dimensions retrieved successfully.");
    }

    @Override
    public ApiResponseReportDimensions createReportDimensions(ApiRequestReportDimensions request) {

        ReportType reportType = reportTypeRepository.findById(request.getReporttypeId())
                .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.REPORT_TYPE, "ReportType not found"));

        ReportDimensions reportDimensions = mapper.map(request, ReportDimensions.class);
        reportDimensions.setReportType(reportType);
        ReportDimensions savedReportDimensions = reportDimensionsRepository.save(reportDimensions);
        return buildResponse(201, List.of(mapToInfo(savedReportDimensions)), "Report Dimensions created successfully");
    }

    private InformationReportDimensions mapToInfo(ReportDimensions reportDimensions) {
        return mapper.map(reportDimensions, InformationReportDimensions.class);
    }

    private ApiResponseReportDimensions buildResponse(int status, List<InformationReportDimensions> data, String message) {
        return new ApiResponseReportDimensions(status, new ReportDimensionsData(data == null ? Collections.emptyList() : data), message);
    }
}
