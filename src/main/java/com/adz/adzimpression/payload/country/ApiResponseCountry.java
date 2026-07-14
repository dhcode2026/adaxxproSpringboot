package com.adz.adzimpression.payload.country;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseCountry implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private CountryData countryData;
    @JsonProperty("message")
    private String message;
}
