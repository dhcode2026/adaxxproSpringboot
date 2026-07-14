package com.adz.adzimpression.payload.device;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseDevice implements Serializable {


    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private DeviceData deviceData;
    @JsonProperty("message")
    private String message;
}
