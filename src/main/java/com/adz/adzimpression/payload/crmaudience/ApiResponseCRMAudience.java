package com.adz.adzimpression.payload.crmaudience;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseCRMAudience  implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private CRMAudienceData crmAudienceData;
    @JsonProperty("message")
    private String message;


}
