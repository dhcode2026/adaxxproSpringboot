package com.adz.adzimpression.payload.manageuser;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestManageUser {

    private String email;
    private String firstName;
    private String lastName;
    private String userAccess;
    private boolean administrative;
    private boolean addFunds;
    private boolean assignAddFunds;
}
