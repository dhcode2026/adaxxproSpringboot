package com.adz.adzimpression.payload.city;

import com.adz.adzimpression.payload.country.CountryData;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseCity implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private CityData cityData;
    @JsonProperty("message")
    private String message;
}
