package com.adz.adzimpression.payload.billing;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BillingStatus {
    private Long userId;
    private Long billingHistoryId;
    private  String status;
}
