package com.adz.adzimpression.service.spendrevenue;

import com.adz.adzimpression.payload.spendrevenue.ApiSpendAndRevenueRequest;
import com.adz.adzimpression.payload.spendrevenue.OverviewResponse;
import jakarta.servlet.http.HttpServletRequest;

public interface SpendRevenueService {

    OverviewResponse spendrevenue(ApiSpendAndRevenueRequest request);

    OverviewResponse spendrevenue(ApiSpendAndRevenueRequest request, HttpServletRequest header_request);
}
