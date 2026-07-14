package com.adz.adzimpression.payload.kibanacountryarchived;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseKibanaCountryArchived {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private KibanaInformationData kibanaInformationData;
    @JsonProperty("message")
    private String message;

}
