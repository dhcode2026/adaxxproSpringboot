package com.adz.adzimpression.payload.impressionctr;

import lombok.*;

import java.util.List;

@Getter
@Setter

@AllArgsConstructor
@NoArgsConstructor
public class ImpressionCtrExchange {
    private String exchange;
    private Long totalWin;
    private Long clicks;
    private Double totalCtr;
    private List<ImpressionCtrCountry> countryData;
}
