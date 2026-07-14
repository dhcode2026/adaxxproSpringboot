package com.adz.adzimpression.payload.Campaign.log;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.sql.Timestamp;

@Data
@AllArgsConstructor
public class ApiResponsePostBackConversionLog {

    private Timestamp clickTime;
    private String eventType;
    private Integer campaignId;
    private String campaignName;
    private String clickId;
}
