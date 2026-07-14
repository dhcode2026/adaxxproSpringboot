package com.adz.adzimpression.payload.manageuser;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseManageUser implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private ManageUserData manageUserData;
    @JsonProperty("message")
    private String message;
}
