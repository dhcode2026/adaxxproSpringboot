package com.adz.adzimpression.service.kibanacreative;

import com.adz.adzimpression.payload.kibanacreative.ApiRequestKibanaCreative;
import com.adz.adzimpression.payload.kibanacreative.KibanaCreativeDTO;
import com.adz.adzimpression.payload.kibanacreative.KibanaCreativeHourlyDTO;
import com.adz.adzimpression.repository.KibanaCreativesReportRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KibanaCreativeServiceImpl implements KibanaCreativeService {

    private final KibanaCreativesReportRepository kibanaCreativesReportRepository;


    @Override
  
       
    @Cacheable(
            value = "kibanaCreativeCache",
            key = "#p1.getHeader('userId')+ '-' +#p0.creativeId + '-' + #p0.campaignId + '-' + #p0.startDate + '-' + #p0.endDate"
    )
     public Page<?> getKibanaCreative(ApiRequestKibanaCreative request, HttpServletRequest header_request, int page, int size) {


   Pageable pageable = PageRequest.of(page, size);
        if(request.getCreativeId()!=null && request.getStartDate()!=null && request.getEndDate()!=null)
        {
            Page<KibanaCreativeHourlyDTO> a= kibanaCreativesReportRepository.findAllHourlyData(request.getCreativeId(),request.getStartDate(),request.getEndDate(),pageable);
            return kibanaCreativesReportRepository.findAllHourlyData(request.getCreativeId(),request.getStartDate(),request.getEndDate(),pageable);
        }
       else if(request.getCreativeId()!=null && request.getCampaignId()==null && request.getStartDate()==null && request.getEndDate()==null)
        {
            return kibanaCreativesReportRepository.findDailyReport(request.getCreativeId(),pageable);
        }
        else if(request.getCampaignId()!=null && request.getStartDate()==null && request.getEndDate()==null ) {
            return kibanaCreativesReportRepository.findAllData(request.getCampaignId(),pageable);
        }
        return null;
    }
}
