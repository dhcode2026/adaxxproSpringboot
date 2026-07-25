package com.adz.adzimpression.payload.spendrevenue;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ApiSpendAndRevenueRequest {
    // Expecting dates in ISO format (yyyy-MM-dd)
    private String startDate;
    private String endDate;
    private Long userId;
}
