package com.adz.adzimpression.payload.assignrole;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseAssignRole {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private AssignRoleData assignRoleData;
    @JsonProperty("message")
    private String message;
}
