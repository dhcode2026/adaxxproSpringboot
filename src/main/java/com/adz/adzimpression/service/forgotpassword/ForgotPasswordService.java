package com.adz.adzimpression.service.forgotpassword;


import com.adz.adzimpression.payload.forgotpassword.ForgotPasswordRequest;
import com.adz.adzimpression.payload.forgotpassword.ResetPasswordRequest;

public interface ForgotPasswordService {

    String checkEmail(ForgotPasswordRequest request);

    String resetPassword(ResetPasswordRequest request);

}