package com.adz.adzimpression.service.evaluationperiod;

import com.adz.adzimpression.model.EvaluationPeriod;
import com.adz.adzimpression.payload.evaluationperiod.ApiRequestEvaluationPeriod;
import com.adz.adzimpression.payload.evaluationperiod.ApiResponseEvaluationPeriod;
import com.adz.adzimpression.payload.evaluationperiod.EvaluationPeriodData;
import com.adz.adzimpression.payload.evaluationperiod.InformationEvaluationPeriod;
import com.adz.adzimpression.repository.EvaluationPeriodRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EvaluationPeriodServiceImpl implements EvaluationPeriodService {


    private final ModelMapper mapper;
    private final EvaluationPeriodRepository evaluationPeriodRepository;
    private final AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseEvaluationPeriod getAllEvaluationPeriod() {

        List<InformationEvaluationPeriod> evaluationPeriodList=evaluationPeriodRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,evaluationPeriodList,"Evaluation periods retrieved successfully.");
    }

    @Override
    public ApiResponseEvaluationPeriod createEvaluationPeriod(ApiRequestEvaluationPeriod apiRequestEvaluationPeriod, HttpServletRequest header) {

        EvaluationPeriod savedEvaluationPeriod=evaluationPeriodRepository.save(mapper.map(apiRequestEvaluationPeriod, EvaluationPeriod.class));
       auditLogService.auditlogsave("Evaluationperiod",savedEvaluationPeriod.getEvaluationPeriodId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestEvaluationPeriod);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedEvaluationPeriod)),"Evaluation period created successfully.");
    }

    private InformationEvaluationPeriod mapToInfo(EvaluationPeriod evaluationPeriod)
    {
        return mapper.map(evaluationPeriod, InformationEvaluationPeriod.class);
    }

    private ApiResponseEvaluationPeriod buildResponse(int status, List<InformationEvaluationPeriod> data, String message)
    {
        return new ApiResponseEvaluationPeriod(status,new EvaluationPeriodData(data==null? Collections.emptyList():data),message);
    }
}
