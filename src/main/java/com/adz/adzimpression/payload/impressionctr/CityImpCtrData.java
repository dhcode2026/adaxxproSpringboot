package com.adz.adzimpression.payload.impressionctr;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class CityImpCtrData {

    private String city;
    private String country;
    private String exchange;

    private Long totalImpressions;
    private Long totalClicks;
    private Long totalConversion;

    private BigDecimal totalCtr;

    /**
     * Native query constructor mapping
     */
    public CityImpCtrData(
            String city,
            String country,
            String exchange,
            Number totalImpressions,
            Number totalClicks,
            Number totalConversion,
            Number totalCtr
    ) {
        this.city = city;
        this.country = country;
        this.exchange = exchange;

        this.totalImpressions = totalImpressions != null ? totalImpressions.longValue() : 0L;
        this.totalClicks = totalClicks != null ? totalClicks.longValue() : 0L;
        this.totalConversion = totalConversion != null ? totalConversion.longValue() : 0L;

        this.totalCtr = totalCtr != null
                ? new BigDecimal(totalCtr.toString())
                : BigDecimal.ZERO;
    }
}