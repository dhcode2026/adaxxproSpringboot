package com.adz.adzimpression.service.kibana.kibanaformula;

import com.adz.adzimpression.model.KibanaTotalBidData;
import com.adz.adzimpression.repository.KibanaTotalBidDataRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
@ConditionalOnProperty(name = "scheduled.enabled", havingValue = "true")
public class KibanaTotalRequestAndResponse {

    @Value("${kibana.url}")
    private String url;

    @Value("${kibana.totalRequestAndResponse.query}")
    private String requestBody;



    private static final Logger log = LoggerFactory.getLogger(KibanaTotalRequestAndResponse.class);

    private final RestTemplate restTemplate;
    private final KibanaTotalBidDataRepository kibanaTotalRequestAndResponse;

    public KibanaTotalRequestAndResponse(
            RestTemplateBuilder builder,
            KibanaTotalBidDataRepository kibanaTotalRequestAndResponse,

            @Value("${kibana.user}") String kibanaUser,
            @Value("${kibana.password}") String kibanaPassword
    ) {

        this.restTemplate = builder
                .basicAuthentication(kibanaUser, kibanaPassword)
                .build();

        this.kibanaTotalRequestAndResponse =
                kibanaTotalRequestAndResponse;
    }

    @Async
   // @Scheduled(fixedRateString = "PT15M")
    @Scheduled(cron = "0 5 * * * *")
    public void callExternalApi() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> requestEntity = new HttpEntity<>(requestBody, headers);

        log.info("========================================================");
        log.info("KibanaTotalRequestAndResponse scheduler triggered");
        log.info("Calling Kibana API URL : {}", url);

        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    String.class
            );

            log.info("Kibana API Response Status : {}", response.getStatusCode());

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.getBody());

            // --- Parse request buckets ---
            JsonNode requestBuckets = root.path("aggregations")
                    .path("by_logtype")
                    .path("buckets")
                    .path("bid_requests")
                    .path("by_exchange")
                    .path("buckets");

            // --- Parse response buckets ---
            JsonNode responseBuckets = root.path("aggregations")
                    .path("by_logtype")
                    .path("buckets")
                    .path("responses")
                    .path("by_exchange")
                    .path("buckets");

            log.info("Parsing response buckets into map...");
            Map<String, Long> responseCounts = new HashMap<>();
            for (JsonNode bucket : responseBuckets) {
                String exchange = bucket.path("key").asText();
                Long count = bucket.path("doc_count").asLong();
                log.info("  Response Bucket -> Exchange: {}, Doc Count: {}", exchange, count);
                responseCounts.put(exchange, count);
            }
            log.info("Total response exchanges parsed : {}", responseCounts.size());

            // --- Update or create records ---
            log.info("Processing request buckets...");
            for (JsonNode bucket : requestBuckets) {

                String exchange = bucket.path("key").asText();
                Long requestCount = bucket.path("doc_count").asLong();
                Long responseCount = responseCounts.getOrDefault(exchange, 0L);

                log.info("--------------------------------------------------");
                log.info("Exchange Name              : {}", exchange);
                log.info("Request Count (this interval): {}", requestCount);
                log.info("Response Count (this interval): {}", responseCount);

                KibanaTotalBidData existingRecords =
                        kibanaTotalRequestAndResponse.findByExchangeName(exchange);

                KibanaTotalBidData data;

                if (existingRecords == null) {
                    log.info("No existing record found — creating new entry for Exchange: {}", exchange);

                    data = new KibanaTotalBidData();
                    data.setExchangeName(exchange);
                    data.setBidTotalRequest(requestCount);
                    data.setBidTotalResponse(responseCount);

                    log.info("New Entry -> Exchange Name     : {}", exchange);
                    log.info("New Entry -> Bid Total Request : {}", requestCount);
                    log.info("New Entry -> Bid Total Response: {}", responseCount);

                } else {
                    log.info("Existing record found — accumulating values for Exchange: {}", exchange);

                    data = existingRecords;

                    Long prevRequest = data.getBidTotalRequest() == null ? 0 : data.getBidTotalRequest();
                    Long prevResponse = data.getBidTotalResponse() == null ? 0 : data.getBidTotalResponse();

                    log.info("Previous Bid Total Request : {}", prevRequest);
                    log.info("Previous Bid Total Response: {}", prevResponse);

                    Long updatedRequest = prevRequest + requestCount;
                    Long updatedResponse = prevResponse + responseCount;

                    data.setBidTotalRequest(updatedRequest);
                    data.setBidTotalResponse(updatedResponse);

                    log.info("Updated Bid Total Request  : {}", updatedRequest);
                    log.info("Updated Bid Total Response : {}", updatedResponse);
                }

                // --- Win Percentage calculation ---
                Long totalRequest = data.getBidTotalRequest();
                Long totalResponse = data.getBidTotalResponse();

                log.info("Total Request  (for win% calc) : {}", totalRequest);
                log.info("Total Response (for win% calc) : {}", totalResponse);

                if (totalRequest != null && totalRequest != 0) {
                    Double winPercentage = (double) totalResponse * 100.0 / totalRequest;
                    data.setBidTotalWinPercentage(winPercentage);
                    log.info("Calculated Win Percentage      : {}", winPercentage);
                } else {
                    data.setBidTotalWinPercentage(0.0);
                    log.warn("Total Request is 0 or null for Exchange: {} — Win Percentage set to 0.0", exchange);
                }

                kibanaTotalRequestAndResponse.save(data);
                log.info("Record saved successfully for Exchange: {}", exchange);
            }

            log.info("========================================================");
            log.info("KibanaTotalRequestAndResponse processing completed.");

        } catch (Exception e) {
            log.error("Error while processing KibanaTotalRequestAndResponse API response: {}", e.getMessage(), e);
        }
    }
}