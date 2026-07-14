package com.adz.adzimpression.payload.exchange;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestExchange {

    private String name;
    private String exchangeEKey;
    private String exchangeIKey;
    private Integer supplyChain;
    private Integer multiBidder;
    private String openRtbVersion;
    private String exchangeUrl;
}
