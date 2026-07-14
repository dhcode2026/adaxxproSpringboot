package com.adz.adzimpression.payload.domainlist;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseDomainList implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private DomainListData domainListData;
    @JsonProperty("message")
    private String message;
}
