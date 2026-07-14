package com.adz.adzimpression.service.cpumonitor;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class SystemMonitorApiService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Autowired
    private JavaMailSender mailSender;

    // Provide safe defaults so application can start even when these properties are not provided.
    @Value("${rtb.api.url:}")
    private String url;

    @Value("${rtb.api.username:}")
    private String username;

    @Value("${rtb.api.password:}")
    private String password;

    // If not configured, default to an empty array to avoid null injection problems
    @Value("${mail.receiver.emails:}")
    private String[] receiverEmails = new String[0];

    private static final int MAX_ATTEMPTS = 3;
    private static final long RETRY_DELAY_MS = 10_000;

    private String buildUrl() {
        return url.endsWith("/") ? url + "ajax" : url + "/ajax";
    }

    private HttpEntity<Map<String, Object>> buildRequest() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> payload = Map.of(
                "command", "loginAdmin",
                "username", username,
                "password", password,
                "subcommand", "O"
        );

        return new HttpEntity<>(payload, headers);
    }

    private ResponseEntity<String> callApiWithRetry() {
        return callApiWithRetry(1);
    }

    private ResponseEntity<String> callApiWithRetry(int attempt) {

        try {

            ResponseEntity<String> response = restTemplate.exchange(
                    buildUrl(),
                    HttpMethod.POST,
                    buildRequest(),
                    String.class
            );

            if (response.getStatusCode().is2xxSuccessful()) {
                System.out.println("API SUCCESS on attempt " + attempt);
                return response;
            }

            throw new RuntimeException(
                    "Received status: " + response.getStatusCode());

        } catch (Exception ex) {

            System.err.println(
                    "API failed on attempt " + attempt +
                            ". Error: " + ex.getMessage());

            if (attempt >= MAX_ATTEMPTS) {

                sendFailureMail(
                        "RTB API Failure Alert",
                        "API call failed after " + MAX_ATTEMPTS + " attempts.\n\n"

                );

                throw new RuntimeException(
                        "API call failed after " + MAX_ATTEMPTS + " attempts"

                );
            }

            try {
                Thread.sleep(RETRY_DELAY_MS);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Retry interrupted", ie);
            }

            return callApiWithRetry(attempt + 1);
        }
    }

    private void sendFailureMail(String subject, String body) {

        try {

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper =
                    new MimeMessageHelper(message, false);

            helper.setTo(receiverEmails);
            helper.setSubject(subject);
            helper.setText(body);

            mailSender.send(message);

        } catch (Exception ex) {

            System.err.println(
                    "Failed to send alert email: " + ex.getMessage());
        }
    }

    public String fetchSystemStatus() {

        ResponseEntity<String> response = callApiWithRetry();
        return response.getBody();
    }

    public boolean isApiAlive() {

        try {
            return callApiWithRetry() != null;
        } catch (Exception ex) {
            return false;
        }
    }
}