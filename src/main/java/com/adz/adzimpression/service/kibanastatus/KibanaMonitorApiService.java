package com.adz.adzimpression.service.kibanastatus;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class KibanaMonitorApiService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${kibana.monitor.api.url}")
    private String apiUrl;

    public boolean isApiAlive() {
        try {
            ResponseEntity<String> response =
                    restTemplate.getForEntity(apiUrl, String.class);

            return response.getStatusCode().is2xxSuccessful();

        } catch (Exception e) {
            return false;
        }
    }
}