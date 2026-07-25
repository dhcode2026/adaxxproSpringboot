package com.adz.adzimpression.payload.billinghistory;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class BillingHistoryData {

    private List<InformationBillingHistory>  informationBillingHistory;
    private Integer page;
    private Integer size;
    private Long totalRows;
    private Long totalPages;

    public BillingHistoryData(List<InformationBillingHistory> informationBillingHistory) {
        this.informationBillingHistory = informationBillingHistory;
    }
}
