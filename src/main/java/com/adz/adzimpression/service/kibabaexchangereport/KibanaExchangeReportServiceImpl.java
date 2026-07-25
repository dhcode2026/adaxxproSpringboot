package com.adz.adzimpression.service.kibabaexchangereport;

import com.adz.adzimpression.payload.kibanaexchangereport.*;
import com.adz.adzimpression.repository.KibanaExchangeReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class KibanaExchangeReportServiceImpl implements KibanaExchangeReportService {

    private final KibanaExchangeReportRepository kibanaExchangeReportRepository;

    @Override
    @Cacheable(
            value = "KibanaExchangeReport",
            key = "#p0.name+ '-' + #p0.startDate+ '-' + #p0.endDate"
    )
    public Object getAllKibanaExchangeReport(ApiRequestKibanaExchangeReport request) {

        if(request.getStartDate()!=null && request.getEndDate()!=null && request.getName()!=null && !request.getStartDate().equals(request.getEndDate())){

            List<InformationKibanaExchangeReport> informationKibanaExchangeReports=kibanaExchangeReportRepository
                    .findAllDataByDate(request.getName(),request.getStartDate(),request.getEndDate());

            informationKibanaExchangeReports.stream()
                    .forEach(report->{

                        double platformEcpm=0.0;
                        double mediaEcpm=0.0;
                        double mediaSpend=0.0;


                        if(report.getPlatformMargin()!=null){

                             platformEcpm=report.getCmpBid()*(report.getPlatformMargin()/100);
                             mediaEcpm=report.getCmpBid()-platformEcpm;
                             mediaSpend = 0;
                        }


                        if (report.getImpression() != null && report.getImpression() != 0) {
                            mediaSpend = (report.getImpression() / 1000.0) * mediaEcpm;
                        }
                        report.setMediaSpend(mediaSpend);
                    });
            return buildResponse(200,informationKibanaExchangeReports,"kibanaExchangeReport data fetched successfully");
        }
        else if(request.getStartDate()!=null && request.getEndDate()!=null && request.getName()!=null && request.getStartDate().equals(request.getEndDate()))
        {


            List<InformationKibanaExchangeReportHourly> informationKibanaExchangeReportHourlies=kibanaExchangeReportRepository
                    .findAllDataByHourly(request.getName(),request.getStartDate(),request.getEndDate());
             informationKibanaExchangeReportHourlies.stream()
                    .forEach(report->{

//                        double platformEcpm=0.0;
//                        double mediaEcpm=0.0;
//                        double mediaSpend=0.0;
//
//                        if(report.getPlatformMargin()!=null && report.getPlatformMargin()!=0 && report.getCmpBid()!=0)
//                        {
//                            platformEcpm=report.getCmpBid()*(report.getPlatformMargin()/100);
//                        }
//
//                        if(report.getCmpBid()!=0)
//                        {
//                             mediaEcpm=report.getCmpBid()-platformEcpm;
//                        }
//
//                        if(report.getImpression()!=0)
//                        {
//                             mediaSpend=(report.getImpression()/1000)*mediaEcpm;
//                        }


                       // report.setMediaSpend(mediaSpend);
                    });
                  return informationKibanaExchangeReportHourlies;
        }
        else {

            List<InformationKibanaExchangeReport> informationKibanaExchangeReports = kibanaExchangeReportRepository
                    .findAllData(request.getName());

            informationKibanaExchangeReports.stream()
                    .forEach(report -> {

                        double platformEcpm = 0.0;
                        double mediaEcpm = 0.0;
                        double mediaSpend = 0.0;
                        double mediaecm = 0.0;

                        if(report.getPlatformMargin()!=null && report.getPlatformMargin()!=0 && report.getCmpBid()!=0)
                        {
                             platformEcpm = report.getCmpBid() * (report.getPlatformMargin() / 100);
                             mediaEcpm = report.getCmpBid() - platformEcpm;
                             mediaSpend = (report.getImpression() / 1000) * mediaEcpm;
                             mediaecm = (report.getRevenue() / report.getImpression()) * 1000;
                        }

                        report.setMediaEcpm(mediaecm);
                        report.setMediaSpend(mediaSpend);
                    });
            return buildResponse(200, informationKibanaExchangeReports, "kibanaExchangeReport data fetched successfully");
        }

    }

    private ApiResponseKibanaExchangeReport buildResponse(int status,List<InformationKibanaExchangeReport> data,String message)
    {
        return new ApiResponseKibanaExchangeReport(status,new KibanaExchangeReportData(data==null? Collections.emptyList():data),message);
    }
}
