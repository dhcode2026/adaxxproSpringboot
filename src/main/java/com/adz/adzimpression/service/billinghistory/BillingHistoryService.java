package com.adz.adzimpression.service.billinghistory;

import com.adz.adzimpression.payload.billinghistory.ApiResponseBillingHistory;

public interface BillingHistoryService {
    ApiResponseBillingHistory getAllBillingHistory(
            Integer page,
            Integer size
    );
}
