package com.adz.adzimpression.payload.dayofweek;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Date;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DayOfWeekAdsBasedResponse {

    private Long creativeId;
    private String dayName;
    private Integer dayOrder;
    private Long totalRequest;
    private Long totalResponse;
    private Long totalWin;
    private String name;
    private String type;
    private Long totalClicks;
    private BigDecimal price;
    private BigDecimal rate;
    private Double totalCtr;



    public DayOfWeekAdsBasedResponse(

            Long creativeId,
            String dayName,
            Integer dayOrder,
            Long totalRequest,
            Long totalResponse,
            Long totalWin,
            String name,
            String type,
            Long totalClicks,
            BigDecimal price,
            BigDecimal rate

    ) {
        this.creativeId = creativeId;
        this.dayName = dayName;
        this.dayOrder = dayOrder;
        this.totalRequest = totalRequest;
        this.totalResponse = totalResponse;
        this.totalWin = totalWin;
        this.name = name;
        this.type = type;
        this.totalClicks = totalClicks;
        this.price = price;
        this.rate = rate;

    }


}

