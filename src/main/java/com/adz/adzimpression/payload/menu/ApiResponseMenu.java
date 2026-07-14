package com.adz.adzimpression.payload.menu;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseMenu implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private MenuData menuData;
    @JsonProperty("message")
    private String message;
}
