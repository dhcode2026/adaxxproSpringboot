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
    public ApiResponseBillingHistory getAllBillingHistory(
            Integer page,
            Integer size
    ) {

//       List<InformationBillingHistory> informationBillingHistories =
//               billingHistoryRepository.findAll().stream()
//                .map(this::mapToBillingHistory).toList();
//
//    return   buildResponse(200,informationBillingHistories,"billingHistory data fetched  successfully");

        int offset = (page - 1) * size;

        List<InformationBillingHistory> informationBillingHistories =
                billingHistoryRepository.findAllRecord(size, offset)
                        .stream()
                        .map(this::mapToBillingHistory)
                        .toList();

        Long totalRows = billingHistoryRepository.getTotalCount();

        return buildResponse(
                200,
                informationBillingHistories,
                page,
                size,
                totalRows,
                "billingHistory data fetched successfully");

    }

    private InformationBillingHistory mapToBillingHistory(BillingHistory billingHistory) {
        return modelMapper.map(billingHistory, InformationBillingHistory.class);
    }

//    public ApiResponseBillingHistory buildResponse(Integer status, List<InformationBillingHistory> data, String message)
//    {
//        return new ApiResponseBillingHistory(status, new BillingHistoryData(data==null? Collections.emptyList():data), message);
//    }

    public ApiResponseBillingHistory buildResponse(
            Integer status,
            List<InformationBillingHistory> data,
            Integer page,
            Integer size,
            Long totalRows,
            String message) {

        Long totalPages = (long) Math.ceil((double) totalRows / size);

        return new ApiResponseBillingHistory(
                status,
                new BillingHistoryData(
                        data == null ? Collections.emptyList() : data,
                        page,
                        size,
                        totalRows,
                        totalPages
                ),
                message
        );
    }
}
