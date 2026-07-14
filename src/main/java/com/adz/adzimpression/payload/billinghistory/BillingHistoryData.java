package com.adz.adzimpression.payload.billinghistory;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class BillingHistoryData {

    private List<InformationBillingHistory>  informationBillingHistory;
}
