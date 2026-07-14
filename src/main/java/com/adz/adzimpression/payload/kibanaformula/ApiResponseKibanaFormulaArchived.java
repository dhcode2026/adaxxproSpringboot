package com.adz.adzimpression.payload.kibanaformula;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseKibanaFormulaArchived implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private KibanaFormulaArchivedData kibanaFormulaArchivedData;
    @JsonProperty("message")
    private String message;
}
