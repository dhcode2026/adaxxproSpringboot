package com.adz.adzimpression.payload.submenu;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseSubMenu implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private SubMenuData subMenuData;
    @JsonProperty("message")
    private String message;
}
