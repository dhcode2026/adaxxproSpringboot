package com.adz.adzimpression.payload.advertiser;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdvertiserDTO {
    private Long userId;
    private String firstName;
    private String lastName;
    private String email;
    private Integer status;
    private Long roleId;
    private Long advertiserId;
    private Long agencyId;
    private String roleName;
}