package com.adz.adzimpression.payload.browser;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseBrowser implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private BrowserData browserData;
    @JsonProperty("message")
    private String message;
}
