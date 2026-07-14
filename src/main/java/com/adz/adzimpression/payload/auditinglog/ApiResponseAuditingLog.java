package com.adz.adzimpression.payload.auditinglog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseAuditingLog implements Serializable {

    @JsonProperty("status")
    private  Integer status;
    @JsonProperty("data")
    private AuditinglogData auditinglogData;
    @JsonProperty("message")
    private  String message;
}
