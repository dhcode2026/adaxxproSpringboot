package com.adz.adzimpression.service.kibana.kibanactr;

import com.adz.adzimpression.model.Campaign;
import com.adz.adzimpression.repository.CampaignRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@ConditionalOnProperty(name = "scheduled.enabled", havingValue ="true")
public class KibanaCtr {

    @Value("${kibana.url}")
    private String url;

    @Value("${kibana.ctr}")
    private String requestBody;

    private final RestTemplate restTemplate;
    private final CampaignRepository campaignRepository;

    public KibanaCtr(
            RestTemplateBuilder builder,
            CampaignRepository campaignRepository,
            @Value("${kibana.user}") String kibanaUser,
            @Value("${kibana.password}") String kibanaPassword
    ) {

        this.restTemplate = builder
                .basicAuthentication(kibanaUser, kibanaPassword)
                .build();
        this.campaignRepository = campaignRepository;

    }


    @Scheduled(cron = "0 0 * * * *")
    public void callExternalApi() {


        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> requestEntity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                requestEntity,
                String.class
        );

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.getBody());

            JsonNode buckets = root
                    .path("aggregations")
                    .path("campaigns")
                    .path("buckets");

            for (JsonNode bucket : buckets) {
                Long campaignId = bucket.path("key").asLong();
                double ctr = bucket.path("ctr").path("value").asDouble();

             Campaign campaign= campaignRepository.findById(campaignId).orElse(null);
                if (campaign != null) {
                    campaign.setPredictedCtr(ctr);
                    campaignRepository.save(campaign);
                }

                System.out.println("Campaign ID: " + campaignId + ", CTR: " + ctr);


            }





        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

}
