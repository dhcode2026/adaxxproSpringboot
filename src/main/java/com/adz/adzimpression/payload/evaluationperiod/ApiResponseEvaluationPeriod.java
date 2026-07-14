package com.adz.adzimpression.payload.evaluationperiod;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseEvaluationPeriod implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private EvaluationPeriodData evaluationPeriodData;
    @JsonProperty("message")
    private String message;
}
