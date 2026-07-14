package com.adz.adzimpression.payload.addons;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseAddons implements Serializable {

    @JsonProperty("status")
    private int status;
    @JsonProperty("data")
    private AddonsData addonsData;
    @JsonProperty("message")
    private String message;
}
