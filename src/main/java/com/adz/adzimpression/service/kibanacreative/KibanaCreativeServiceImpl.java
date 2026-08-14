package com.adz.adzimpression.service.kibanacreative;

import com.adz.adzimpression.payload.kibanacreative.ApiRequestKibanaCreative;
import com.adz.adzimpression.payload.kibanacreative.KibanaCreativeHourlyDTO;
import com.adz.adzimpression.repository.KibanaCreativesReportRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class KibanaCreativeServiceImpl implements KibanaCreativeService  {

    private final KibanaCreativesReportRepository kibanaCreativesReportRepository;


    @Override
  

//    @Cacheable(
//            value = "kibanaCreativeCache",
//            key = "#p1.getHeader('userId')+ '-' +#p0.creativeId + '-' + #p0.campaignId + '-' + #p0.startDate + '-' + #p0.endDate + '-' +#p2 + '-' + #p3"
//    )

     public Object getKibanaCreative(ApiRequestKibanaCreative request, HttpServletRequest header_request, int page, int size) {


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
        else if(request.getCampaignId()!=null && request.getStartDate()==null && request.getEndDate()==null )
        {
            return kibanaCreativesReportRepository.findAllData(request.getCampaignId(),pageable);
        }

        Map<String,Object> map=new HashMap<>();

        map.put("status",200);
        map.put("data", List.of());
        map.put("message","data not found");
        return map;
    }
}
