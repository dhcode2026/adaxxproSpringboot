package com.adz.adzimpression.payload.kibanaformula;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestKibanaFormulaArchived {

    private Long userId;
    private boolean allBrandAccess;
    private List<Long> brandId;
    private List<Long> campaignId;
    private List<Long> groupId;
    private List<String> userRole;
    private  String startDate;
    private  String endDate;
    private boolean detailReport;
}
