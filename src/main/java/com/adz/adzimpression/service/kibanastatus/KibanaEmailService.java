package com.adz.adzimpression.service.kibanastatus;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class KibanaEmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("#{'${mail.receiver.emails}'.split(',')}")
    private String[] toEmails;

    public void sendServerDownAlert() {

        try {
            SimpleMailMessage message = new SimpleMailMessage();

            message.setTo(toEmails);
            message.setSubject("Kibana API DOWN Alert");
            message.setText(
                    "Kibana API is DOWN after retries.\n\n" +
                            "Time: " + java.time.LocalDateTime.now()
            );

            mailSender.send(message);

            System.out.println("Email sent");

        } catch (Exception e) {
            System.out.println("Email failed: " + e.getMessage());
        }
    }
}