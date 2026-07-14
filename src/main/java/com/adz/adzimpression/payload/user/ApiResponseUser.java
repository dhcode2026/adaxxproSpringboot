package com.adz.adzimpression.payload.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseUser implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private UserData userData;
    @JsonProperty("message")
    private String message;
}
