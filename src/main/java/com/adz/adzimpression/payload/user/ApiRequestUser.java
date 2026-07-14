package com.adz.adzimpression.payload.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestUser {

    private String email;
    private String password;
    private Long agencyId;
    private Long advertiserId;
    private Long roleId;
    private Long userId;
    private String firstName;
    private String lastName;

    private String phoneNumber;
    private String companyName;
    private String profileImage;
    private Long accountManagerId;
}
