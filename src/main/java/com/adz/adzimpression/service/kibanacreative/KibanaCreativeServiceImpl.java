package com.adz.adzimpression.service.kibanacreative;

import com.adz.adzimpression.payload.kibanacreative.ApiRequestKibanaCreative;
import com.adz.adzimpression.payload.kibanacreative.KibanaCreativeDTO;
import com.adz.adzimpression.repository.KibanaCreativesReportRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KibanaCreativeServiceImpl implements KibanaCreativeService {

    private final KibanaCreativesReportRepository kibanaCreativesReportRepository;


    @Override
    public List<?> getKibanaCreative(ApiRequestKibanaCreative request, HttpServletRequest header_request) {



        if(request.getCreativeId()!=null && request.getStartDate()!=null && request.getEndDate()!=null)
        {
            return kibanaCreativesReportRepository.findAllHourlyData(request.getCreativeId(),request.getStartDate(),request.getEndDate());
        }
       else if(request.getCreativeId()!=null && request.getCampaignId()==null && request.getStartDate()==null && request.getEndDate()==null)
        {
            return kibanaCreativesReportRepository.findDailyReport(request.getCreativeId());
        }
        else if(request.getCampaignId()!=null && request.getStartDate()==null && request.getEndDate()==null ) {
            return kibanaCreativesReportRepository.findAllData(request.getCampaignId());
        }
        return null;
    }
}
