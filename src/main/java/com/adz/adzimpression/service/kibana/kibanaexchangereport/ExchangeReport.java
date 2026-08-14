package com.adz.adzimpression.service.kibana.kibanaexchangereport;

import com.adz.adzimpression.model.KibanaExchangeReport;
import com.adz.adzimpression.repository.KibanaExchangeReportRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.*;
import java.util.ArrayList;
import java.util.List;

@Service
@ConditionalOnProperty(name = "scheduled.enabled", havingValue = "true")
public class ExchangeReport {

    private static final Logger logger = LoggerFactory.getLogger(ExchangeReport.class);

    @Value("${kibana.url}")
    private String url;

    @Value("${kibana.exchange.query}")
    private String requestBodyTemplate;


    private final KibanaExchangeReportRepository repository;
    private final RestTemplate restTemplate;
    private final ObjectMapper mapper = new ObjectMapper();

    public ExchangeReport(
            KibanaExchangeReportRepository repository,
            RestTemplateBuilder builder,

            @Value("${kibana.user}") String kibanaUser,
            @Value("${kibana.password}") String kibanaPassword
    ) {

        this.repository = repository;

        this.restTemplate = builder
                .basicAuthentication(kibanaUser, kibanaPassword)
                .build();
    }

    @Scheduled(cron = "0 0 * * * ?")
    public void callExternalApi() {
        logger.info("Exchange report (hourly) started");
        fetchAndSave(LocalDate.now(ZoneOffset.UTC));
    }

    @Scheduled(cron = "0 15 0 * * ?")
    public void finalizePreviousDay() {
        LocalDate yesterday = LocalDate.now(ZoneOffset.UTC).minusDays(1);
        logger.info("Exchange report finalization started for {}", yesterday);
        fetchAndSave(yesterday);
    }

    private void fetchAndSave(LocalDate reportDate) {
        try {
            LocalDateTime start = reportDate.atStartOfDay();
            LocalDateTime end   = reportDate.plusDays(1).atStartOfDay();

            repository.deleteTodayData(start, end);
                logger.info("existing rows for {} before re-insert",  reportDate);

            JsonNode root = fetchFromKibana(reportDate);
            JsonNode hours = root.path("aggregations").path("hourly").path("buckets");

            logger.info("Total hourly buckets received for {}: {}", reportDate, hours.size());

            List<KibanaExchangeReport> reports = new ArrayList<>();

            for (JsonNode hourBucket : hours) {
                String   hour      = hourBucket.path("key_as_string").asText();
                JsonNode exchanges = hourBucket.path("by_exchange").path("buckets");

                for (JsonNode exchange : exchanges) {
                    String name          = exchange.path("key").asText();
                    int    request       = exchange.path("total_request").path("doc_count").asInt(0);
                    int    responseCount = exchange.path("total_response").path("doc_count").asInt(0);
                    int    wins          = exchange.path("wins").path("unique_wins").path("value").asInt(0);
                    int    clicks        = exchange.path("clicks").path("unique_clicks").path("value").asInt(0);
                    double fillRate      = request == 0 ? 0 : ((double) responseCount / request) * 100;

                    KibanaExchangeReport report = new KibanaExchangeReport();
                    report.setName(name);
                    report.setHour(hour);
                    report.setTotalRequest(request);
                    report.setTotalResponse(responseCount);
                    report.setImpression(wins);
                    report.setClicks(clicks);
                    report.setTotalFillRate(fillRate);

                    reports.add(report);
                }
            }

            repository.saveAll(reports);
            logger.info("Exchange report completed for {}. inserted={}", reportDate, reports.size());

        } catch (Exception e) {
            logger.error("Exchange report failed for {}", reportDate, e);
        }
    }

    private JsonNode fetchFromKibana(LocalDate reportDate) throws Exception {
        String gte = reportDate + "T00:00:00Z";
        String lte = reportDate + "T23:59:59Z";

        String requestBody = this.requestBodyTemplate
                .replace("\"now/d\"",       "\"" + gte + "\"")
                .replace("\"now/d+23h/h\"", "\"" + lte + "\"");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<String> response =
                restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

        return mapper.readTree(response.getBody());
    }
}