package com.adz.adzimpression.payload.browserlanguage;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseBrowserLanguage implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private BrowserLanguageData browserLanguageData;
    @JsonProperty("message")
    private String message;
}
