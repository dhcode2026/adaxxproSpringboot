package com.adz.adzimpression.service.billing;

import com.adz.adzimpression.model.Billing;
import com.adz.adzimpression.payload.billing.ApiRequestBilling;
import com.adz.adzimpression.payload.billing.ApiResponseBilling;
import com.adz.adzimpression.payload.billing.BillingStatus;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;


public interface BillingService {
    List<Billing> getAllBillings();

    Object createBilling(ApiRequestBilling request,HttpServletRequest header);

    Object updatestatus(BillingStatus billingStatus, HttpServletRequest httpServletRequest);

}
