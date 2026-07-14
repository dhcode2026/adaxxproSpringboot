package com.adz.adzimpression.service.AuditLogService;

import com.adz.adzimpression.model.AuditingLog;
import com.adz.adzimpression.payload.auditinglog.ApiResponseAuditingLog;
import com.adz.adzimpression.payload.auditinglog.AuditinglogData;
import com.adz.adzimpression.payload.auditinglog.AuditinglogDatewiseRequest;
import com.adz.adzimpression.payload.auditinglog.InformationAuditing;
import com.adz.adzimpression.repository.AuditingLogRepository;
import com.adz.adzimpression.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.time.LocalDateTime;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
public class AuditLogServiceImpl implements AuditLogService {


    @Autowired
    private AuditingLogRepository auditingLogRepository;

    @Autowired
    private UserRepository userRepository;



    private final ModelMapper mapper = new ModelMapper();


    private final ObjectMapper mapperobj =
            new ObjectMapper().registerModule(new JavaTimeModule());

    public void auditlogsave(String attribute,
                             Long attributeId,
                             Long userId,
                             String status,
                             Object requestPayload) {

        AuditingLog auditingLog = new AuditingLog();

        auditingLog.setAttribute(attribute);
        auditingLog.setAttributeId(attributeId);
        auditingLog.setCreatedBy(userId);
        auditingLog.setEventStatus(status);

        try {

            String eventJson =
                    mapperobj.writeValueAsString(requestPayload);

            auditingLog.setEvent(eventJson);

        } catch (Exception e) {
            e.printStackTrace();
        }

        auditingLogRepository.save(auditingLog);
    }

    public ApiResponseAuditingLog getalllogs(AuditinglogDatewiseRequest request) {


         if(request.getNeedfilteredData()){


             List<InformationAuditing> logs = auditingLogRepository
                     .findByCreatedAtBetween(request.getStartDate(), request.getEndDate())
                     .stream()
                     .map(this::mapToInfo)
                     .toList();
             return  buildResponse(200,logs,"Logs fetched successfully");
         }


         List<InformationAuditing> auditinglogs = auditingLogRepository.findAll().stream()
                 .map(this::mapToInfo).toList();


        return buildResponse(200,auditinglogs,"Logs fetched successfully");


    }


    private InformationAuditing mapToInfo(AuditingLog auditingLog)
    {
        InformationAuditing dto = mapper.map(auditingLog, InformationAuditing.class);

        if (auditingLog.getCreatedAt() != null) {
            dto.setCreatedAt(auditingLog.getCreatedAt().toLocalDate());
        }

        String user = String.valueOf(userRepository.findUsersEmail(auditingLog.getCreatedBy()));

        if(user !=null){
            dto.setName(user);
        }

        try {
            Object eventObj = mapperobj.readValue(
                    auditingLog.getEvent(),
                    Object.class
            );

            dto.setEvent(eventObj);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return dto;

    }

    private ApiResponseAuditingLog buildResponse(int status, List<InformationAuditing> data, String message)
    {
        return new ApiResponseAuditingLog(status,new AuditinglogData(data==null ? Collections.emptyList():data), message);
    }

}