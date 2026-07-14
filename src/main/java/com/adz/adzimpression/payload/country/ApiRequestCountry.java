package com.adz.adzimpression.payload.country;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestCountry {

    private String name;
    private String iso3;
    private Integer numericCode;
    private String iso2;
    private Integer phonecode;
    private String capital;
    private String currency;
    private String currencyName;
    private String currencySymbol;
    private String tld;
    @Column(name = "native")
    private String natives;
    private String region;
    private Integer regionId;
    private String subregion;
    private Integer subregionId;
    private String nationality;
    private String timezones;
    private String translations;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String emoji;
    private String emojiu;
    private Integer flag;
    private String wikidataid;
}
