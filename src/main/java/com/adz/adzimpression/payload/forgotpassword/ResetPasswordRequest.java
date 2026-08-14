package com.adz.adzimpression.payload.forgotpassword;

import lombok.Data;

@Data
public class ResetPasswordRequest {

    private String token;

    private String password;

}