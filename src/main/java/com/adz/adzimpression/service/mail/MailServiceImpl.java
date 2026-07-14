package com.adz.adzimpression.service.mail;

import com.adz.adzimpression.payload.mail.ApiRequestMail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailServiceImpl implements MailService {

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public String sendMail(ApiRequestMail apiRequestMail) {

        SimpleMailMessage mailMessage = new SimpleMailMessage();

        mailMessage.setTo(apiRequestMail.getTo());
        mailMessage.setSubject(apiRequestMail.getSubject());
        mailMessage.setText(apiRequestMail.getBody());
        mailMessage.setFrom("dharaneesh0203@gmail.com");
        mailSender.send(mailMessage);
        return "Mail Sent successfully!";
    }
}
