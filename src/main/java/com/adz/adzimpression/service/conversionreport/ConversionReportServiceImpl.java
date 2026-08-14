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
import org.springframework.stereotype.Service;

import org.springframework.security.access.AccessDeniedException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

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
            return buildFullResponse(rows);
        }
        else if (roleHelper.isAgency()) {
            if (roleHelper.validateAccess(campaign.getAgencyId(), Long.valueOf(header_request.getHeader("userId")))) {
                List<Object[]> rows = conversionReportRepository.findAll(request.getCampaignId());
                return buildFullResponse(rows);
            }
            throw new AccessDeniedException("Access denied");


        } else if (roleHelper.isAdvertiser()) {
            if (roleHelper.validateAccess(campaign.getAdvertiserId(), Long.valueOf(header_request.getHeader("userId")))) {
                List<Object[]> rows = conversionReportRepository.findAll(request.getCampaignId());
                return buildFullResponse(rows);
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
                       return buildFullResponse(rows);
                   }
                  else if (roleHelper.validateAccess(campaign.getAdvertiserId(),Long.valueOf(header_request.getHeader("advertiserId"))))
                  {

                        List<Object[]> rows = conversionReportRepository.findAll(request.getCampaignId());
                        return buildFullResponse(rows);
                  }

                  throw new AccessDeniedException("Access denied");
              }
              else
              {
                  if(roleHelper.validateAccess(campaign.getUserId(),Long.valueOf(header_request.getHeader("userId"))))
                  {

                        List<Object[]> rows = conversionReportRepository.findAll(request.getCampaignId());
                        return buildFullResponse(rows);
                  }
                  else if (roleHelper.validateAccess(campaign.getAgencyId(),Long.valueOf(header_request.getHeader("agencyId"))))
                  {

                        List<Object[]> rows = conversionReportRepository.findAll(request.getCampaignId());
                        return buildFullResponse(rows);
                  }
                  else
                  {
                      throw new AccessDeniedException("Access denied");
                  }
              }
        }

    }

    private Map<String, Object> buildFullResponse(List<Object[]> rows) {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> structured = new ArrayList<>();
        long clickSum = 0L;
        if (rows != null) {
            for (Object[] row : rows) {
                if (row == null) continue;
                Map<String, Object> r = new HashMap<>();
                // map expected columns: event_name, event_type, camp_id, exchange_name, event_revenu, total_count
                r.put("event_name", row.length > 0 ? row[0] : null);
                r.put("event_type", row.length > 1 ? row[1] : null);
                r.put("camp_id", row.length > 2 ? row[2] : null);
                r.put("exchange_name", row.length > 3 ? row[3] : null);
                r.put("event_revenu", row.length > 4 ? row[4] : null);
                Number countNum = null;
                if (row.length > 5 && row[5] instanceof Number) countNum = (Number) row[5];
                else if (row.length > 1 && row[1] instanceof Number) countNum = (Number) row[1];
                long c = countNum != null ? countNum.longValue() : 0L;
                r.put("total_count", c);
                structured.add(r);
                Object ev = r.get("event_name");
                if (ev != null && "click".equalsIgnoreCase(ev.toString())) clickSum += c;
            }
        }
        result.put("rows", structured);
        result.put("click", clickSum);
        return result;
    }
    private Campaign findByIdOrThrow(Long id){
        return campaignRepository.findById(id).orElseThrow(()->new ResourceNotFoundException(404, ResourceType.CAMPAIGN,"campaign  not found"));
    }
}
