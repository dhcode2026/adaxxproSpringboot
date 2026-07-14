package com.adz.adzimpression.payload.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public  class AdData {

    private Long creativeId;
    private Long totalRequest;
    private Long totalResponse;
    private Long totalWin;
    private String name;
    private String type;
    private Long totalClicks;
    private Double price;
    private Double rate;
    private Double totalSpend;

    public AdData(Long creativeId, Long totalRequest, Long totalResponse, Long totalWin, String name, String type,  Long totalClicks,  Double price, Double rate) {
        this.creativeId = creativeId;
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