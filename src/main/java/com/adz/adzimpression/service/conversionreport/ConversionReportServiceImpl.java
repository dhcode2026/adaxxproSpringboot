package com.adz.adzimpression.service.conversionreport;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Campaign;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.conversionreport.ApiRequestConversionReport;
import com.adz.adzimpression.repository.CampaignRepository;
import com.adz.adzimpression.repository.ConversionReportRepository;
import com.adz.adzimpression.security.service.SecurityRoleHelper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import org.springframework.security.access.AccessDeniedException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class ConversionReportServiceImpl implements ConversionReportService {

    private  ConversionReportRepository conversionReportRepository;
    private  SecurityRoleHelper roleHelper;
    private  CampaignRepository campaignRepository;


    @Override
    public Object getAllConversionReport(ApiRequestConversionReport request , HttpServletRequest header_request) {

        Campaign campaign = findByIdOrThrow(request.getCampaignId());

        if (roleHelper.isSuperAdmin()) {
            List<Object[]> rows = conversionReportRepository.findAll(request.getCampaignId());

            Map<String, Object> response = new HashMap<>();

            for (Object[] row : rows) {

                String name = (String) row[0];
                Long count = (Long) row[1];
                response.put(name, count);
            }
            return response;
        }
        else if (roleHelper.isAgency()) {
            if (roleHelper.validateAccess(campaign.getAgencyId(), Long.valueOf(header_request.getHeader("userId")))) {
                List<Object[]> rows = conversionReportRepository.findAll(request.getCampaignId());

                Map<String, Object> response = new HashMap<>();

                for (Object[] row : rows) {

                    String name = (String) row[0];
                    Long count = (Long) row[1];
                    response.put(name, count);
                }
                return response;
            }
            throw new AccessDeniedException("Access denied");


        } else if (roleHelper.isAdvertiser()) {
            if (roleHelper.validateAccess(campaign.getAdvertiserId(), Long.valueOf(header_request.getHeader("userId")))) {
                List<Object[]> rows = conversionReportRepository.findAll(request.getCampaignId());

                Map<String, Object> response = new HashMap<>();

                for (Object[] row : rows) {

                    String name = (String) row[0];
                    Long count = (Long) row[1];
                    response.put(name, count);
                }
                return response;
            }
            throw new AccessDeniedException("Access denied");
            }
        else
        {
              if(header_request.getHeader("advertiserId") != null)
              {
                  if(roleHelper.validateAccess(campaign.getUserId(),Long.valueOf(header_request.getHeader("userId"))))
                  {

                      List<Object[]> rows = conversionReportRepository.findAll(request.getCampaignId());

                      Map<String, Object> response = new HashMap<>();

                      for (Object[] row : rows) {

                          String name = (String) row[0];
                          Long count = (Long) row[1];
                          response.put(name, count);
                      }
                      return response;                  }
                  else if (roleHelper.validateAccess(campaign.getAdvertiserId(),Long.valueOf(header_request.getHeader("advertiserId"))))
                  {

                      List<Object[]> rows = conversionReportRepository.findAll(request.getCampaignId());

                      Map<String, Object> response = new HashMap<>();

                      for (Object[] row : rows) {

                          String name = (String) row[0];
                          Long count = (Long) row[1];
                          response.put(name, count);
                      }
                      return response;                  }

                  throw new AccessDeniedException("Access denied");
              }
              else
              {
                  if(roleHelper.validateAccess(campaign.getUserId(),Long.valueOf(header_request.getHeader("userId"))))
                  {

                      List<Object[]> rows = conversionReportRepository.findAll(request.getCampaignId());

                      Map<String, Object> response = new HashMap<>();

                      for (Object[] row : rows) {

                          String name = (String) row[0];
                          Long count = (Long) row[1];
                          response.put(name, count);
                      }
                      return response;                  }
                  else if (roleHelper.validateAccess(campaign.getAgencyId(),Long.valueOf(header_request.getHeader("agencyId"))))
                  {

                      List<Object[]> rows = conversionReportRepository.findAll(request.getCampaignId());

                      Map<String, Object> response = new HashMap<>();

                      for (Object[] row : rows) {

                          String name = (String) row[0];
                          Long count = (Long) row[1];
                          response.put(name, count);
                      }
                      return response;
                  }
                  else
                  {
                      throw new AccessDeniedException("Access denied");
                  }
              }
        }

    }
    private Campaign findByIdOrThrow(Long id){
        return campaignRepository.findById(id).orElseThrow(()->new ResourceNotFoundException(404, ResourceType.CAMPAIGN,"campaign  not found"));
    }
}
