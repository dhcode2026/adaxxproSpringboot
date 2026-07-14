package com.adz.adzimpression.payload.reportdimensions;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseReportDimensions implements Serializable {
    @JsonProperty("status")
    private Integer status;

    @JsonProperty("data")
    private ReportDimensionsData reportDimensionsData;

    @JsonProperty("message")
    private String message;
}
