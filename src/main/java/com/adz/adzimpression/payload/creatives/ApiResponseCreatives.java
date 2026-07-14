package com.adz.adzimpression.payload.creatives;

import com.adz.adzimpression.payload.country.CountryData;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseCreatives implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private CreativesData creativesData;
    @JsonProperty("message")
    private String message;
}
