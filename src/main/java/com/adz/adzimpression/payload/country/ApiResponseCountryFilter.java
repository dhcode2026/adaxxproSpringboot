package com.adz.adzimpression.payload.country;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiResponseCountryFilter {

    private Long cityId;
    private String cityName;
    private Long stateId;
    private String stateName;
    private Long countryId;
    private String countryName;
    private Object countryLatitude;
    private Object countryLongitude;
    private Object countryiso2;
    private Object countryiso3;
    private Object stateLatitude;
    private Object stateLongitude;
    private Object stateiso2;
    private Object statusiso3;
    private Object cityLatitude;
    private Object cityLongitude;
}
