package com.adz.adzimpression.payload.role;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseRole implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private  RoleData roleData;
    @JsonProperty("message")
    private String message;
}
