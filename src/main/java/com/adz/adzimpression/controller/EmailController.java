package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.mail.ApiRequestMail;
import com.adz.adzimpression.service.mail.MailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/gmail")
@RequiredArgsConstructor
public class EmailController {


    private final MailService mailService;


    @PostMapping("/sendMail")
    public ResponseEntity<String> sendMail(@RequestBody ApiRequestMail apiRequestMail)
    {
        return ResponseEntity.ok(mailService.sendMail(apiRequestMail));
    }
}
