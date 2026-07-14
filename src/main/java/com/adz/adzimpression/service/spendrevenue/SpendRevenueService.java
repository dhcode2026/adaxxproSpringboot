package com.adz.adzimpression.service.spendrevenue;

import com.adz.adzimpression.payload.spendrevenue.ApiSpendAndRevenueRequest;
import com.adz.adzimpression.payload.spendrevenue.OverviewResponse;

public interface SpendRevenueService {

    OverviewResponse spendrevenue(ApiSpendAndRevenueRequest request);
}
