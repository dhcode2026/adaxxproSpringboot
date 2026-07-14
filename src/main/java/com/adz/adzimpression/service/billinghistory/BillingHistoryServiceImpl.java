package com.adz.adzimpression.service.billinghistory;

import com.adz.adzimpression.model.BillingHistory;
import com.adz.adzimpression.payload.billinghistory.ApiResponseBillingHistory;
import com.adz.adzimpression.payload.billinghistory.BillingHistoryData;
import com.adz.adzimpression.payload.billinghistory.InformationBillingHistory;
import com.adz.adzimpression.payload.role.ApiResponseRole;
import com.adz.adzimpression.payload.role.InformationRole;
import com.adz.adzimpression.payload.role.RoleData;
import com.adz.adzimpression.repository.BillingHistoryRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@AllArgsConstructor
public class BillingHistoryServiceImpl implements BillingHistoryService {

    private BillingHistoryRepository billingHistoryRepository;
    private ModelMapper modelMapper;

    @Override
    public ApiResponseBillingHistory getAllBillingHistory() {

       List<InformationBillingHistory> informationBillingHistories= billingHistoryRepository.findAll().stream()
                .map(this::mapToBillingHistory).toList();
    return   buildResponse(200,informationBillingHistories,"billingHistory data fetched  successfully");

    }

    private InformationBillingHistory mapToBillingHistory(BillingHistory billingHistory) {
        return modelMapper.map(billingHistory, InformationBillingHistory.class);
    }

    public ApiResponseBillingHistory buildResponse(Integer status, List<InformationBillingHistory> data, String message)
    {
        return new ApiResponseBillingHistory(status, new BillingHistoryData(data==null? Collections.emptyList():data), message);
    }
}
