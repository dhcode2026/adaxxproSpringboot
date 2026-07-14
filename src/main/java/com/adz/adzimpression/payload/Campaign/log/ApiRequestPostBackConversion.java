package com.adz.adzimpression.payload.Campaign.log;

import lombok.Data;

@Data
public class ApiRequestPostBackConversion {

    private String startDate;
    private String endDate;
    private boolean clickLog;
    private boolean conversionLog;
    private boolean postBackLog;
}
