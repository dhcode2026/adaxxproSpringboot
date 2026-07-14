
package com.adz.adzimpression.payload.reporttype;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseReportType implements Serializable {
    @JsonProperty("status")
    private Integer status;

    @JsonProperty("data")
    private ReportTypeData reportTypeData;

    @JsonProperty("message")
    private String message;
}
