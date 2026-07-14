package com.adz.adzimpression.payload.authentication;

import com.adz.adzimpression.payload.user.AdvertiserListResponse;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class LoginResponse {

    private String username;
    private String email;
    private Long userId;
    private String token;
    private List<String> roles;
    private Long roleId;
    private Long agencyId;
    private Long advertiserId;
    private List<AdvertiserListResponse> advertiserListResponse;
    private AdvertiserListResponse accountManager;
}
