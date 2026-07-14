package com.adz.adzimpression.service.cpumonitor;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${mail.sender.email}")
    private String senderEmail;

    @Value("${mail.sender.name}")
    private String senderName;

    @Value("${mail.receiver.emails}")
    private String[] receiverEmails;

    private void sendMail(String subject, String text) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");

       
            helper.setFrom(String.format("\"%s\" <%s>", senderName, senderEmail));

            helper.setTo(receiverEmails);
            helper.setSubject(subject);
            helper.setText(text, false); 

            mailSender.send(message);

            System.out.println("Email sent: " + subject);

        } catch (Exception e) {
            System.out.println("Email error: " + e.getMessage());
        }
    }

    public void sendServerDownAlert() {
        sendMail("RTB Server Down", "Your RTB server is down");
    }

    public void sendCpuHighAlert(double cpu) {
        sendMail("⚠ CPU Alert (HIGH)", "CPU usage is high: " + cpu + "%");
    }

    public void sendCpuCriticalAlert(double cpu) {
        sendMail("🚨 CPU CRITICAL ALERT", "CPU usage is critical: " + cpu + "%");
    }
}