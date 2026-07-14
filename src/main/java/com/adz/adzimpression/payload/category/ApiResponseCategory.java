package com.adz.adzimpression.payload.category;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseCategory implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private CategoryData categoryData;
    @JsonProperty("message")
    private String message;
}
