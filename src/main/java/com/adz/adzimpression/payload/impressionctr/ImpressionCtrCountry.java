package com.adz.adzimpression.payload.impressionctr;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
public class ImpressionCtrCountry {
    private String country;
    private Long totalImpressions;
    private Long totalClicks;
    private Long totalConversion;
    private BigDecimal totalCtr;
    private List<ImpressionCtrDetail> countryData;
}

