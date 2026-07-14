package com.adz.adzimpression.service.forgotpassword;

import com.adz.adzimpression.payload.forgetpassword.ForgotPasswordRequest;
import com.adz.adzimpression.payload.forgetpassword.ResetPasswordRequest;

public interface ForgotPasswordService {

    String checkEmail(ForgotPasswordRequest request);

    String resetPassword(ResetPasswordRequest request);

}