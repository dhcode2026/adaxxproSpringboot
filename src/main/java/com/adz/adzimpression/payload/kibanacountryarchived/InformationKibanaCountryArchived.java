package com.adz.adzimpression.payload.kibanacountryarchived;

import lombok.*;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationKibanaCountryArchived {

    private String country;
    private String region;
    private String city;
    private String observedCPM;
    private String adzType;
    private String exchange;
    private Long yesterdayAuction;



}
