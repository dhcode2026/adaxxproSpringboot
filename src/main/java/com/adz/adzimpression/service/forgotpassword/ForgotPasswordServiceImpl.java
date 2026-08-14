package com.adz.adzimpression.service.forgotpassword;

import com.adz.adzimpression.model.PasswordResetToken;
import com.adz.adzimpression.payload.forgotpassword.ForgotPasswordRequest;
import com.adz.adzimpression.payload.forgotpassword.ResetPasswordRequest;
import com.adz.adzimpression.payload.mail.ApiRequestMail;
import com.adz.adzimpression.repository.PasswordResetTokenRepository;
import com.adz.adzimpression.repository.UserRepository;
import com.adz.adzimpression.service.mail.MailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.adz.adzimpression.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.UUID;
import java.sql.Timestamp;

@Service
@RequiredArgsConstructor
public class ForgotPasswordServiceImpl implements ForgotPasswordService {

    private final UserRepository userRepository;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final MailService mailService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public String checkEmail(ForgotPasswordRequest request) {

        Optional<User> user = userRepository.findByEmail(request.getEmail());

        if (user.isEmpty()) {
            return "Email not found";
        }

        UUID token = UUID.randomUUID();

        PasswordResetToken passwordResetToken = new PasswordResetToken();

        passwordResetToken.setUserId(user.get().getUserId());

        passwordResetToken.setToken(token);

        passwordResetToken.setStatus(1);

        Timestamp currentTime = new Timestamp(System.currentTimeMillis());

        passwordResetToken.setCreatedAt(currentTime);





        passwordResetTokenRepository.save(passwordResetToken);

        ApiRequestMail apiRequestMail = new ApiRequestMail();

        apiRequestMail.setTo(request.getEmail());

        apiRequestMail.setSubject("Reset Your Password");

        String resetLink = "https://dsp.adaxxpro.com/reset-password/" + token;


        apiRequestMail.setBody(
                "Hello,\n\n" +
                        "Click the link below to reset your password.\n\n" +
                        resetLink +
                        "\n\nThis link can only be used once."
        );

        mailService.sendMail(apiRequestMail);
        return "Password reset link has been sent to your email.";
    }

    @Override
    public String resetPassword(ResetPasswordRequest request) {

        Optional<PasswordResetToken> passwordResetToken =
                passwordResetTokenRepository.findByToken(UUID.fromString(request.getToken()));

        if (passwordResetToken.isEmpty()) {
            return "Invalid Token";
        }

        if (passwordResetToken.get().getStatus() != 1) {
            return "Token is already used or inactive";
        }



        Optional<User> user =
                userRepository.findById(passwordResetToken.get().getUserId());

        if (user.isEmpty()) {
            return "User not found";
        }

        user.get().setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user.get());

        passwordResetToken.get().setStatus(0);

        passwordResetToken.get().setUpdatedAt(
                new Timestamp(System.currentTimeMillis())
        );

        passwordResetTokenRepository.save(passwordResetToken.get());

        return "Password Updated Successfully";
    }
}