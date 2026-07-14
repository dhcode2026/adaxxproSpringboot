package com.adz.adzimpression.service.kibana.kibanacampaigndomain;

import com.adz.adzimpression.model.KibanaCampaignDomain;
import com.adz.adzimpression.repository.CampaignRepository;
import com.adz.adzimpression.repository.KibanaCampaignDomainRepository;
import com.adz.adzimpression.service.kibana.kibanaformula.KibanaFormulaApi;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@Service
@ConditionalOnProperty(name = "scheduled.enabled", havingValue = "true")
public class CampaignDomain {

    private static final Logger log = LoggerFactory.getLogger(CampaignDomain.class);

    @Value("${kibana.url}")
    private String url;

    @Value("${kibana.domain1.query}")
    private String requestBody1;

    @Value("${kibana.domain2.query}")
    private String requestBody2;



    private final RestTemplate restTemplate;
    private final KibanaCampaignDomainRepository kibanaCampaignDomainRepository;
    private final CampaignRepository campaignRepository;

    public CampaignDomain(
            RestTemplateBuilder builder,
            CampaignRepository campaignRepository,
            KibanaCampaignDomainRepository kibanaCampaignDomainRepository,

            @Value("${kibana.user}") String kibanaUser,
            @Value("${kibana.password}") String kibanaPassword
    ) {

        this.restTemplate = builder
                .basicAuthentication(kibanaUser, kibanaPassword)
                .build();

        this.kibanaCampaignDomainRepository =
                kibanaCampaignDomainRepository;

        this.campaignRepository = campaignRepository;
    }


    @Scheduled(cron = "0 5 0 * * ?")
    public void callExternalApi()
    {

        log.info("Start Calling external API from kibanaDomain {} ", LocalDateTime.now());

        String domain=null;
        String exchange=null;
        Long  campaignId=0L;
        String creativeId=null;
        String requestId=null;
        Double CPMBid=0.0;



        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(requestBody1,headers);

        ResponseEntity<String> response = restTemplate
                .exchange(
                        url,
                        HttpMethod.POST,
                        entity,
                        String.class
                );

        try {

            String jsonResponse = response.getBody();
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(jsonResponse);

            JsonNode buckets = root.path("aggregations")
                    .path("group_by_all")
                    .path("buckets");

            for (JsonNode bucket : buckets) {

                 domain = bucket
                        .path("key")
                        .path("domain")
                        .asText("-");

                 exchange = bucket
                        .path("key")
                        .path("exchange")
                        .asText("-");

                 campaignId=bucket
                        .path("key")
                        .path("campaign_id")
                        .asLong();

                 creativeId=bucket
                        .path("key")
                        .path("creative_id")
                        .asText("-");


                 requestId=bucket
                        .path("key")
                        .path("request_id")
                        .asText("-");


                com.adz.adzimpression.model.Campaign campaign=campaignRepository.findById(campaignId).orElse(null);

                if(campaign!=null)
                {
                    CPMBid=campaign.getPrice();
                }

                KibanaCampaignDomain kibanaCampaignDomain=new KibanaCampaignDomain();
                kibanaCampaignDomain.setDomain(domain);
                kibanaCampaignDomain.setExchange(exchange);
                kibanaCampaignDomain.setCampaignId(campaignId);
                kibanaCampaignDomain.setCreativeId(creativeId);
                kibanaCampaignDomain.setRequestId(requestId);
                kibanaCampaignDomain.setCPMBid(CPMBid);

                LocalDateTime reportTime = ZonedDateTime.now(ZoneId.of("UTC"))
                        .minusMinutes(55)
                        .toLocalDateTime();

                kibanaCampaignDomain.setCreatedAt(reportTime);

                kibanaCampaignDomainRepository.save(kibanaCampaignDomain);
            }


        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        try {

            HttpHeaders headers2 = new HttpHeaders();
            headers2.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<String> entity2 = new HttpEntity<>(requestBody2,headers2);

            ResponseEntity<String> responseEntity=restTemplate
                    .exchange(
                            url,
                            HttpMethod.POST,
                            entity2,
                            String.class
                    );

            String jsonResponse = responseEntity.getBody();
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(jsonResponse);

            JsonNode buckets = root.path("aggregations")
                    .path("group_by_all")
                    .path("buckets");

            for (JsonNode bucket : buckets) {

                Long campaignIdCheck=bucket
                        .path("key")
                        .path("campaign_id")
                        .asLong();

                String requestIdCheck=bucket
                        .path("key")
                        .path("request_id")
                        .asText("-");

                Integer clicks=bucket
                        .path("clicks")
                        .path("doc_count")
                        .asInt();

                KibanaCampaignDomain data=kibanaCampaignDomainRepository.findByCampaignIdAndRequestId(campaignIdCheck,requestIdCheck);

                    if(data!=null) {
                        Integer updatedClicks = data.getClicks() + clicks;
                        data.setClicks(updatedClicks);
                        kibanaCampaignDomainRepository.save(data);
                    }



            }

            log.info("End Calling external API from kibanaDomain {} ", LocalDateTime.now());


        }
        catch (Exception e)
            {
            e.printStackTrace();
            }
    }

}
