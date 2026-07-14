package com.adz.adzimpression.service.billing;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.*;
import com.adz.adzimpression.payload.billing.*;
import com.adz.adzimpression.repository.BillingHistoryRepository;
import com.adz.adzimpression.repository.BillingRepository;
import com.adz.adzimpression.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;

@Service
@AllArgsConstructor
public class BillingServiceImpl implements BillingService {

    private BillingRepository billingRepository;
    private UserRepository userRepository;
    private BillingHistoryRepository billingHistoryRepository;


    private final ModelMapper mapper;

    public List<Billing> getAllBillings() {
        return billingRepository.findAll();
    }

    @Override
    public Object createBilling(ApiRequestBilling request,HttpServletRequest header){


        BillingHistory billingHistory=new BillingHistory();
        billingHistory.setUserId(request.getUserId());
        billingHistory.setFundAdd(request.getFundAdd());
        billingHistory.setUserName(userRepository.findUsersEmail(request.getUserId()));
        billingHistory.setUuid(UUID.randomUUID());
        billingHistoryRepository.save(billingHistory);

        Map<Object,Object> map=new HashMap<>();

        map.put("status",201);
        map.put(BillingHistory.class,billingHistory);
        map.put(String.class,"BillingHistory created successfully");
        return map;
    }

    public Object updatestatus(BillingStatus request, HttpServletRequest httpServletRequest ){

        BillingHistory billingHistoryPending = billingHistoryRepository.findByBillingHistoryIdAndUserId(request.getBillingHistoryId(),request.getUserId())
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.BILLING_HISTORY,"billingHistory not found"));

        if(request.getStatus().equalsIgnoreCase("approved"))
        {

            Billing billing=billingRepository.findByUserId(request.getUserId()).
                    orElse(null);

            if(billing!=null)
            {
                billing.setTotalFund(billing.getTotalFund()+billingHistoryPending.getFundAdd());
                billing.setAvailableFund(billing.getAvailableFund()+billingHistoryPending.getFundAdd());
                billingRepository.save(billing);

                BillingHistory billingHistory=new BillingHistory();
                billingHistory.setUuid(billingHistoryPending.getUuid());
                billingHistory.setUserName(userRepository.findUsersEmail(request.getUserId()));
                billingHistory.setUserId(billingHistoryPending.getUserId());
                billingHistory.setStatus(Status.APPROVED);
                billingHistory.setFundAdd(billingHistoryPending.getFundAdd());
                billingHistory.setAvailableFund(billing.getAvailableFund());
                billingHistory.setTotalFund(billing.getTotalFund());
                billingHistory.setStatusUpdatedBy(billingHistoryRepository.findEmailByUserId(Long.valueOf(httpServletRequest.getHeader("userId"))));
                billingHistory.setApprovedAt(LocalDateTime.now());
                billingHistoryRepository.save(billingHistory);

                return buildResponse(200,Collections.singletonList(mapToInfo(billing)),"Billing updated successfully");
            }
            else
            {
                Billing newBilling=new Billing();
                newBilling.setUserId(request.getUserId());
                newBilling.setTotalFund(billingHistoryPending.getFundAdd());
                newBilling.setAvailableFund(billingHistoryPending.getFundAdd());
                billingRepository.save(newBilling);


                BillingHistory billingHistory=new BillingHistory();
                billingHistory.setUuid(billingHistoryPending.getUuid());
                billingHistory.setUserId(billingHistoryPending.getUserId());
                billingHistory.setStatus(Status.APPROVED);
                billingHistory.setUserName(userRepository.findUsersEmail(request.getUserId()));
                billingHistory.setFundAdd(billingHistoryPending.getFundAdd());
                billingHistory.setAvailableFund(billingHistoryPending.getFundAdd());
                billingHistory.setTotalFund(billingHistoryPending.getFundAdd());
                billingHistory.setStatusUpdatedBy(billingHistoryRepository.findEmailByUserId(Long.valueOf(httpServletRequest.getHeader("userId"))));
                billingHistory.setApprovedAt(LocalDateTime.now());
                billingHistoryRepository.save(billingHistory);

                return buildResponse(200,Collections.singletonList(mapToInfo(newBilling)),"Billing created successfully");
            }



        }



       BillingHistory rejectedBillingHistory=new BillingHistory();
        rejectedBillingHistory.setUserId(request.getUserId());
        rejectedBillingHistory.setUuid(billingHistoryPending.getUuid());
        rejectedBillingHistory.setStatus(Status.REJECTED);
        rejectedBillingHistory.setApprovedAt(LocalDateTime.now());
        rejectedBillingHistory.setStatusUpdatedBy(billingHistoryRepository.findEmailByUserId(Long.valueOf(httpServletRequest.getHeader("userId"))));
        rejectedBillingHistory.setFundAdd(billingHistoryPending.getFundAdd());
        rejectedBillingHistory.setUserName(userRepository.findUsersEmail(request.getUserId()));
        rejectedBillingHistory.setAvailableFund(billingHistoryPending.getFundAdd());



        Map<Object,Object> map=new HashMap<>();
        map.put("status",200);
        map.put("billingStatus",Status.REJECTED);
        return map;
    }


    private InformationBilling mapToInfo(Billing billingdata)
    {
        return mapper.map(billingdata, InformationBilling.class);
    }

    private ApiResponseBilling buildResponse(int status, List<InformationBilling> data, String message)
    {
        return new ApiResponseBilling(status,new BillingData(data==null?Collections.emptyList():data),message);
    }



}
