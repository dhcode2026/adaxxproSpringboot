package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.forgetpassword.ForgotPasswordRequest;
import com.adz.adzimpression.payload.forgetpassword.ResetPasswordRequest;
import com.adz.adzimpression.service.forgotpassword.ForgotPasswordServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/forgotPassword")
@RequiredArgsConstructor
public class ForgotPasswordController {

    private final ForgotPasswordServiceImpl forgotPasswordService;

    @PostMapping("/checkEmail")
    public ResponseEntity<String> checkEmail(
            @RequestBody ForgotPasswordRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED).body(forgotPasswordService.checkEmail(request));
    }

    @PostMapping("/resetPassword")
    public ResponseEntity<String> resetPassword(@RequestBody ResetPasswordRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED).body(forgotPasswordService.resetPassword(request));
    }

}