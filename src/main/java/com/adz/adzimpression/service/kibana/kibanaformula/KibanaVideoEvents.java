package com.adz.adzimpression.service.kibana.kibanaformula;

import com.adz.adzimpression.model.KibanaVideoEventReport;
import com.adz.adzimpression.repository.KibanaFormulaRepository;
import com.adz.adzimpression.repository.KibanaVideoEventReportRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@Service
@Slf4j
@ConditionalOnProperty(name = "scheduled.enabled", havingValue = "true")
public class KibanaVideoEvents {

    @Value("${kibana.url}")
    private String url;

    @Value("${kibana.video.query}")
    private String requestBody;


    private final RestTemplate restTemplate;
    private final KibanaFormulaRepository kibanaFormulaRepository;
    private final KibanaVideoEventReportRepository kibanaVideoEventReportRepository;

    public KibanaVideoEvents(
            RestTemplateBuilder builder,
            KibanaFormulaRepository kibanaFormulaRepository,
            KibanaVideoEventReportRepository kibanaVideoEventReportRepository,

            @Value("${kibana.user}") String kibanaUser,
            @Value("${kibana.password}") String kibanaPassword
    ) {

        this.restTemplate = builder
                .basicAuthentication(kibanaUser, kibanaPassword)
                .build();

        this.kibanaFormulaRepository = kibanaFormulaRepository;

        this.kibanaVideoEventReportRepository =
                kibanaVideoEventReportRepository;
    }

    //@Transactional
   // @Scheduled(fixedRate = 3600000)
    @Scheduled(cron = "0 40 * * * ?")
    public void callExternalApi() {

        log.info("KibanaVideoEvents scheduler triggered");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> requestEntity =
                new HttpEntity<>(requestBody, headers);

        try {

            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    String.class
            );

            log.info("Kibana API response received successfully");

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.getBody());

            JsonNode buckets = root.path("aggregations")
                    .path("by_exchange")
                    .path("buckets");

            log.info("Total exchange buckets found: {}", buckets.size());

            for (JsonNode bucket : buckets) {

                String exchangeName = bucket.path("key").asText();

                log.info("Processing exchange: {}", exchangeName);

                JsonNode data = bucket.path("by_adid").path("buckets");

                for (JsonNode dataBucket : data) {

                    Long campaignId = dataBucket.path("key").asLong();

                    log.info("Processing campaignId: {}", campaignId);

                    JsonNode videoReport =
                            dataBucket.path("by_crid").path("buckets");

                    for (JsonNode video : videoReport) {

                        Long creativeId = video.get("key").asLong();

                        int startCount = video.get("start_count")
                                .path("doc_count").asInt();

                        int percent25 = video.get("25_count")
                                .path("doc_count").asInt();

                        int percent50 = video.get("50_count")
                                .path("doc_count").asInt();

                        int percent75 = video.get("75_count")
                                .path("doc_count").asInt();

                        int completeCount = video.get("complete_count")
                                .path("doc_count").asInt();

                        int resumeCount = video.get("resume_count")
                                .path("doc_count").asInt();

                        int pauseCount = video.get("pause_count")
                                .path("doc_count").asInt();

                        int muteCount = video.get("mute_count")
                                .path("doc_count").asInt();

                        int unmuteCount = video.get("unmute_count")
                                .path("doc_count").asInt();

                        int fullscreenCount = video.get("fullscreen_count")
                                .path("doc_count").asInt();

                        log.info(
                                "Saving report -> Exchange: {}, CampaignId: {}, CreativeId: {}",
                                exchangeName,
                                campaignId,
                                creativeId
                        );

                        KibanaVideoEventReport kibanaVideoEventReport =
                                new KibanaVideoEventReport();

                        kibanaVideoEventReport.setCampaignId(campaignId);
                        kibanaVideoEventReport.setCreativeId(creativeId);
                        kibanaVideoEventReport.setStartCount(startCount);
                        kibanaVideoEventReport.setPercent25(percent25);
                        kibanaVideoEventReport.setPercent50(percent50);
                        kibanaVideoEventReport.setPercent75(percent75);
                        kibanaVideoEventReport.setCompleteCount(completeCount);
                        kibanaVideoEventReport.setResume_count(resumeCount);
                        kibanaVideoEventReport.setPauseCount(pauseCount);
                        kibanaVideoEventReport.setMute_count(muteCount);
                        kibanaVideoEventReport.setUnmute_count(unmuteCount);
                        kibanaVideoEventReport.setExchangeName(exchangeName);
                        kibanaVideoEventReport.setFullscreen_count(fullscreenCount);

                        LocalDateTime reportTime = ZonedDateTime.now(ZoneId.of("UTC"))
                                .minusMinutes(45)
                                .toLocalDateTime();
                        kibanaVideoEventReport.setCreatedAt(reportTime);
                        kibanaVideoEventReport.setDate(reportTime);

                        kibanaVideoEventReportRepository
                                .save(kibanaVideoEventReport);

                        log.info(
                                "Saved video event report successfully for creativeId: {}",
                                creativeId
                        );
                    }
                }
            }

            log.info("KibanaVideoEvents scheduler execution completed");

        } catch (Exception ex) {

            log.error("Error occurred while processing Kibana video events", ex);
        }
    }
}