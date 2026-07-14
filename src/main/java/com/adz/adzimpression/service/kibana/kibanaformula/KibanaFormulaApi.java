package com.adz.adzimpression.service.kibana.kibanaformula;

import com.adz.adzimpression.model.Campaign;
import com.adz.adzimpression.model.Groups;
import com.adz.adzimpression.model.KibanaFormula;
import com.adz.adzimpression.repository.CampaignRepository;
import com.adz.adzimpression.repository.KibanaFormulaRepository;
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

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@ConditionalOnProperty(name = "scheduled.enabled", havingValue = "true")
public class KibanaFormulaApi {

    @Value("${kibana.url}")
    private String url;

    @Value("${kibana.formula.query}")
    private String requestBody;



    private static final Logger log = LoggerFactory.getLogger(KibanaFormulaApi.class);

    private final RestTemplate restTemplate;
    private final CampaignRepository campaignRepository;
    private final KibanaFormulaRepository kibanaFormulaRepository;

    public KibanaFormulaApi(
            RestTemplateBuilder builder,
            CampaignRepository campaignRepository,
            KibanaFormulaRepository kibanaFormulaRepository,

            @Value("${kibana.user}") String kibanaUser,
            @Value("${kibana.password}") String kibanaPassword
    ) {

        this.restTemplate = builder
                .basicAuthentication(kibanaUser, kibanaPassword)
                .build();

        this.kibanaFormulaRepository = kibanaFormulaRepository;

        this.campaignRepository = campaignRepository;
    }


//    @Scheduled(cron = "0 5/15 * * * *")
    public void callExternalApi() {

        log.info("Start Calling external API from KibanaFormulaApi {} ", LocalDateTime.now());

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
            List<Long> campaignInBucket=new ArrayList<>();
            List<Long> liveCampaign = campaignRepository.findCampaign();
            log.info("get response: " + root);

            JsonNode buckets = root
                    .path("aggregations")
                    .path("by_exchange")
                    .path("buckets");

            if (buckets.isEmpty()) {
                log.info("buckets is empty");
                log.info("liveCampaign {}", liveCampaign);

                for(Long id:liveCampaign){
                    KibanaFormula kibanaFormula = new KibanaFormula(id, 0, 0, 0, 0, 0, 0, 0, 0.0, 0.0, 0.0, 0.0, BigDecimal.ZERO, 0.0, 0.0, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, 0, 0, null, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,null);
                    ZonedDateTime reportTime = ZonedDateTime.now(ZoneId.of("UTC"))
                            .minusMinutes(20);

                    kibanaFormula.setCreatedAt(reportTime);
                    kibanaFormula.setUpdatedAt(ZonedDateTime.now(ZoneId.of("UTC")));
                    kibanaFormula.setDate(reportTime.toLocalDate());
                    kibanaFormulaRepository.save(kibanaFormula);

                }
                log.info("Empty KibanaFormula saved with default values");
                return;
            }
            for (JsonNode bucket : buckets) {

                String exchange=bucket.path("key").asText("-");

                JsonNode campaignIdBuckets = bucket.path("by_campaign")
                        .path("buckets");

                for (JsonNode campaignBucket : campaignIdBuckets) {

                    Long campaignId = campaignBucket.path("key").asLong();
                    campaignInBucket.add(campaignId);

                    Integer totalClicks = campaignBucket
                            .path("clicks")
                            .path("click_count")
                            .path("value")
                            .asInt(-1);

                    Integer totalRequest = campaignBucket
                            .path("total_requests")
                            .path("value")
                            .asInt(-1);

                    Integer conversion = campaignBucket
                            .path("conversion_docs")
                            .path("conversions")
                            .path("value")
                            .asInt(-1);

                    Integer totalPixels = campaignBucket
                            .path("pixels")
                            .path("pixel_count")
                            .path("value")
                            .asInt(0);

                    Integer totalCost = 0;

                    Integer totalWin = campaignBucket
                            .path("wins_docs")
                            .path("unique_wins")
                            .path("value")
                            .asInt(0);

                    Integer totalResponse = campaignBucket
                            .path("response_buffer_docs")
                            .path("doc_count")
                            .asInt(0);

                    Double ctr = campaignBucket
                            .path("ctr")
                            .path("value")
                            .asDouble(-1);

                    Double cvr = campaignBucket
                            .path("cvr")
                            .path("value")
                            .asDouble(-1);

                    Double winPercentage = 0.0;

                    Double impressionsWon = 0.0;

                    BigDecimal totalRevenue = BigDecimal.valueOf(0);
                    BigDecimal ecpm = BigDecimal.valueOf(0);
                    Double mediaSpend = 0.0;
                    BigDecimal epc = BigDecimal.valueOf(0);
                    BigDecimal totalRpm = BigDecimal.valueOf(0);
                    BigDecimal roas = BigDecimal.valueOf(0);
                    BigDecimal revenuePerConversion = BigDecimal.valueOf(0);

                    // Log raw Kibana parsed fields
                    log.info("==================== Campaign Raw Data ====================");
                    log.info("Campaign ID           : {}", campaignId);
                    log.info("Total Clicks          : {}", totalClicks);
                    log.info("Total Request         : {}", totalRequest);
                    log.info("Conversion            : {}", conversion);
                    log.info("Total Pixels          : {}", totalPixels);
                    log.info("Total Cost (default)  : {}", totalCost);
                    log.info("Total Win             : {}, time :{}", totalWin,LocalDateTime.now());
                    log.info("Total Response        : {}", totalResponse);
                    log.info("CTR                   : {}", ctr);
                    log.info("CVR                   : {}", cvr);
                    log.info("Win Percentage (init) : {}", winPercentage);
                    log.info("Impressions Won       : {}", impressionsWon);
                    log.info("Total Revenue (init)  : {}", totalRevenue);
                    log.info("eCPM (init)           : {}", ecpm);
                    log.info("Media Spend (init)    : {}", mediaSpend);
                    log.info("EPC (init)            : {}", epc);
                    log.info("Total RPM (init)      : {}", totalRpm);
                    log.info("ROAS (init)           : {}", roas);
                    log.info("Revenue/Conversion (init): {}", revenuePerConversion);

                    Integer totalBudget = campaignRepository.findTotalBudgetById(campaignId);
                    Campaign campaign = campaignRepository.findById(campaignId).orElse(null);

                    log.info("Total Budget (from DB): {}", totalBudget);

                    if (campaign != null) {

                        log.info("Campaign found in DB  : ID={}, Price={}", campaignId, campaign.getPrice());

                        Integer ecpc = 0;
                        Integer ecpa = 0;

                        try {
                            ecpc = totalBudget / totalClicks;
                            ecpa = totalBudget / conversion;
                        } catch (Exception e) {
                            log.warn("Division error computing eCPC/eCPA for Campaign ID: {} — defaulting to 0. Reason: {}", campaignId, e.getMessage());
                            ecpc = 0;
                            ecpa = 0;
                        }

                        log.info("eCPC                  : {}", ecpc);
                        log.info("eCPA                  : {}", ecpa);

                        // Cost calculation
                        Double price = campaign.getPrice();
                        Double cost = (price / 1000) * totalWin;
                        log.info("Campaign Price        : {}", price);
                        log.info("Calculated Cost       : {}", cost);
                        campaign.setCost(cost);
                        // campaignRepository.save(campaign);
                        log.info("Campaign cost updated and saved for Campaign ID: {}", campaignId);

                        // Win percentage calculation
                        Double kibanaWinPercentageCalculation = (double) totalWin / totalResponse * 100;
                        log.info("Win Percentage (calc) : {}", kibanaWinPercentageCalculation);
                        System.out.println(campaign.getGroups().getGroupId()+" group camp");

                        // Platform margin calculation
                        Groups groups = campaign.getGroups();
                        System.out.println(groups.getGroupId()+" group");
                        Double campaignPrice = campaign.getPrice();
                        Double platformMargin = groups.getRate();
                        log.info("Campaign Price (group): {}", campaignPrice);
                        log.info("Platform Margin       : {}", platformMargin);

                        // Bid Publisher calculation
                        Double calculate = campaignPrice - platformMargin;
                        Double bidPublisher = campaignPrice - calculate / 100;
                        log.info("Bid Publisher         : {}", bidPublisher);

                        // Platform Fee calculation
                        Double platformFee = totalWin * platformMargin / 1000;
                        log.info("Platform Fee          : {}", platformFee);


                        Double platformEcpm = price * platformMargin / 100;
                        Double mediaEcpm = price - platformEcpm;

                        // Media Spend calculation
                        Double MediaSpend = (totalWin / 1000.0) * mediaEcpm;
                        log.info("Media Spend (calc)    : {}", MediaSpend);


                        // Platform Spend
                        Double platformSpend = (totalWin / 1000.0) * platformEcpm;


                        // Total Spend calculation
                        Double totalSpend = mediaSpend + platformSpend;
                        log.info("Total Spend           : {}", totalSpend);

                        // eCPM calculation
                        Double eCPM = totalSpend / totalWin * 1000;
                        log.info("eCPM (calc)           : {}", eCPM);


                        KibanaFormula kibanaFormula = new KibanaFormula(
                                campaignId,
                                totalClicks,
                                totalRequest,
                                conversion,
                                totalPixels,
                                totalCost,
                                totalWin,
                                totalResponse,
                                ctr,
                                cvr,
                                kibanaWinPercentageCalculation,
                                impressionsWon,
                                totalRevenue,
                                eCPM,
                                MediaSpend,
                                epc,
                                totalRpm,
                                roas,
                                revenuePerConversion,
                                ecpc,
                                ecpa,
                                campaign,
                                bidPublisher,
                                platformFee,
                                totalSpend,
                                platformMargin,
                                platformEcpm,
                                mediaEcpm,
                                platformSpend,
                                exchange
                        );


                        ZonedDateTime reportTime = ZonedDateTime.now(ZoneId.of("UTC"))
                                .minusMinutes(20);

                        kibanaFormula.setCreatedAt(reportTime);
                        kibanaFormula.setUpdatedAt(ZonedDateTime.now(ZoneId.of("UTC")));
                        kibanaFormula.setDate(reportTime.toLocalDate());

                        kibanaFormulaRepository.save(kibanaFormula);
                        log.info("New KibanaFormula saved for Campaign ID: {}", campaignId);
                    }

                    log.info("------------------------------------------------------------");
                }



            }

            log.info("campaignInBucker {}",campaignInBucket);
            log.info("campainInLive {}",liveCampaign);
            for (Long id :liveCampaign)
            {
                if(!campaignInBucket.contains(id))
                {
                    KibanaFormula kibanaFormula = new KibanaFormula(id, 0, 0, 0, 0, 0, 0, 0, 0.0, 0.0, 0.0, 0.0, BigDecimal.ZERO, 0.0, 0.0, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, 0, 0, null, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,null);
                    ZonedDateTime reportTime = ZonedDateTime.now(ZoneId.of("UTC"))
                            .minusMinutes(20);

                    kibanaFormula.setCreatedAt(reportTime);
                    kibanaFormula.setUpdatedAt(ZonedDateTime.now(ZoneId.of("UTC")));
                    kibanaFormula.setDate(reportTime.toLocalDate());
                    kibanaFormulaRepository.save(kibanaFormula);
                }
            }
            campaignInBucket.clear();
            liveCampaign.clear();
            log.info("End Calling external API from KibanaFormulaApi {} ", LocalDateTime.now());


        }catch (Exception e) {
            log.error("Error while processing KibanaFormula API response: {}", e.getMessage(), e);
        }
    }
}