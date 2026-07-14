package com.adz.adzimpression.payload.impressionctr;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class ImpressionCtrDetail {
    private String campaignName;
    private String exchange;
    private Long totalImpressions;
    private Long totalClicks;
    private Long totalConversion;
    private BigDecimal totalCtr;
}

