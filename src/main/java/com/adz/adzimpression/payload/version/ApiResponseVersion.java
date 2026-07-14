package com.adz.adzimpression.payload.version;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseVersion implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private VersionData versionData;
    @JsonProperty("message")
    private String message;
}
