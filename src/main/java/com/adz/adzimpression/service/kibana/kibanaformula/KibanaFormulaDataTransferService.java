package com.adz.adzimpression.service.kibana.kibanaformula;

import com.adz.adzimpression.model.Campaign;
import com.adz.adzimpression.model.KibanaFormula;
import com.adz.adzimpression.model.KibanaFormulaArchive;
import com.adz.adzimpression.repository.CampaignRepository;
import com.adz.adzimpression.repository.KibanaFormulaArchiveRepository;
import com.adz.adzimpression.repository.KibanaFormulaRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
@ConditionalOnProperty(name = "scheduled.enabled", havingValue = "true")
public class KibanaFormulaDataTransferService {

    private static final Logger log = LoggerFactory.getLogger(KibanaFormulaDataTransferService.class);

    private final KibanaFormulaRepository kibanaFormulaRepository;
    private final KibanaFormulaArchiveRepository kibanaFormulaArchiveRepository;
    private final CampaignRepository campaignRepository;

//    @Scheduled(cron = "0 0 * * * *")
    private void transferData() {

        Set<Long> campaignIdList = kibanaFormulaRepository.getCampaignId();

        for (Long campaignId : campaignIdList) {

            Set<String> exchanges = kibanaFormulaRepository.findDistinctExchangesByCampaignId(campaignId);

            if (exchanges == null || exchanges.isEmpty()) {
                log.warn("No exchanges found for campaignId: {}", campaignId);
                continue;
            }

            Campaign campaign = campaignRepository.findById(campaignId).orElse(null);

            if (campaign == null) {
                log.warn("Campaign not found for ID: {}", campaignId);
                continue;
            }

            for (String exchange : exchanges) {

                List<KibanaFormula> kibanaFormulasList =
                        kibanaFormulaRepository.findAllByCampaignIdAndDate(
                                campaignId, LocalDate.now(ZoneId.of("Asia/Kolkata")), exchange);

                if (kibanaFormulasList == null || kibanaFormulasList.isEmpty()) {
                    log.warn("No Kibana data for campaignId: {} and exchange: {}", campaignId, exchange);
                    continue;
                }

                int totalClicks = 0;
                int totalRequest = 0;
                int conversion = 0;
                int totalPixels = 0;
                int totalCost = 0;
                int totalWin = 0;
                int totalResponse = 0;

                double ctr = 0.0;
                double cvr = 0.0;
                double winPercentage = 0.0;
                double impressionsWon = 0.0;

                BigDecimal totalRevenue = BigDecimal.ZERO;
                double ecpm = 0.0;
                double mediaSpend = 0.0;
                BigDecimal epc = BigDecimal.ZERO;
                BigDecimal totalRpm = BigDecimal.ZERO;
                BigDecimal roas = BigDecimal.ZERO;
                BigDecimal revenuePerConversion = BigDecimal.ZERO;

                int totalEcpc = 0;
                int totalEcpa = 0;

                double completionRate = 0.0;
                int startCount = 0;
                int percent25 = 0;
                int percent50 = 0;
                int completeCount = 0;
                int percent75 = 0;

                double bidPublisher = 0.0;
                double platformFee = 0.0;
                double totalSpend = 0.0;
                double platformMargin = 0.0;
                double platformEcpm = 0.0;
                double mediaEcpm = 0.0;
                Double platformSpend = 0.0;

                for (KibanaFormula kf : kibanaFormulasList) {

                    if (kf == null) continue;

                    totalClicks += Optional.ofNullable(kf.getTotalClicks()).orElse(0);
                    totalRequest += Optional.ofNullable(kf.getTotalRequest()).orElse(0);
                    conversion += Optional.ofNullable(kf.getConversion()).orElse(0);
                    totalPixels += Optional.ofNullable(kf.getTotalPixels()).orElse(0);
                    totalWin += Optional.ofNullable(kf.getTotalWin()).orElse(0);
                    totalResponse += Optional.ofNullable(kf.getTotalResponse()).orElse(0);

                    cvr += Optional.ofNullable(kf.getCvr()).orElse(0.0);

                    totalRevenue = totalRevenue.add(Optional.ofNullable(kf.getTotalRevenue()).orElse(BigDecimal.ZERO));
                    epc = epc.add(Optional.ofNullable(kf.getEpc()).orElse(BigDecimal.ZERO));
                    totalRpm = totalRpm.add(Optional.ofNullable(kf.getTotalRpm()).orElse(BigDecimal.ZERO));
                    roas = roas.add(Optional.ofNullable(kf.getRoas()).orElse(BigDecimal.ZERO));
                    revenuePerConversion = revenuePerConversion.add(Optional.ofNullable(kf.getRevenuePerConversion()).orElse(BigDecimal.ZERO));

                    totalEcpc += Optional.ofNullable(kf.getTotalEcpc()).orElse(0);
                    totalEcpa += Optional.ofNullable(kf.getTotalEcpa()).orElse(0);

                    completionRate += Optional.ofNullable(kf.getCompletionRate()).orElse(0.0);
                    startCount += Optional.ofNullable(kf.getStartCount()).orElse(0);
                    percent25 += Optional.ofNullable(kf.getPercent25()).orElse(0);
                    percent50 += Optional.ofNullable(kf.getPercent50()).orElse(0);
                    completeCount += Optional.ofNullable(kf.getCompleteCount()).orElse(0);
                    percent75 += Optional.ofNullable(kf.getPercent75()).orElse(0);
                    bidPublisher += Optional.ofNullable(kf.getBidPublisher()).orElse(0.0);
                    platformMargin = kf.getPlatformMargin();
                    platformEcpm = kf.getPlatformEcpm();
                    mediaEcpm = kf.getMediaEcpm();
                }

                platformFee = totalWin * platformMargin / 100;
                mediaSpend = totalWin / 1000.0 * mediaEcpm;
                platformSpend = totalWin / 1000.0 * platformEcpm;

                if (totalResponse > 0) {
                    winPercentage = (double) totalWin / totalResponse * 100;
                }

                impressionsWon = (double) (totalWin * 95) / 100;

                if (impressionsWon > 0) {
                    ctr = (double) totalClicks / totalWin * 100;
                }

                totalSpend = mediaSpend + platformSpend;

                if (impressionsWon > 0) {
                    ecpm = totalSpend / impressionsWon * 1000;
                }

                totalCost = (int) (mediaSpend + platformFee);

                KibanaFormulaArchive data = kibanaFormulaArchiveRepository
                        .findByCampaignIdAndDateAndExchange(
                                campaignId, LocalDate.now(ZoneId.of("Asia/Kolkata")), exchange);

                ZonedDateTime reportTime = ZonedDateTime.now(ZoneId.of("UTC")).minusMinutes(20);

                if (data == null) {
                    KibanaFormulaArchive archive = new KibanaFormulaArchive(
                            campaignId, totalClicks, totalRequest, conversion, totalPixels, totalCost,
                            totalWin, totalResponse, ctr, cvr, winPercentage, impressionsWon,
                            totalRevenue, ecpm, mediaSpend, epc, totalRpm, roas,
                            revenuePerConversion, totalEcpc, totalEcpa, completionRate,
                            startCount, percent25, percent50, completeCount, percent75,
                            bidPublisher, platformFee, totalSpend, platformMargin, platformEcpm,
                            mediaEcpm, platformSpend, exchange
                    );

                    archive.setCreatedAt(reportTime);
                    archive.setUpdatedAt(ZonedDateTime.now(ZoneId.of("UTC")));
                    archive.setDate(reportTime.toLocalDate());

                    kibanaFormulaArchiveRepository.save(archive);
                } else {
                    data.setCampaignId(campaignId);
                    data.setTotalClicks(totalClicks);
                    data.setTotalRequest(totalRequest);
                    data.setConversion(conversion);
                    data.setTotalPixels(totalPixels);
                    data.setTotalWin(totalWin);
                    data.setTotalCost(totalCost);
                    data.setTotalResponse(totalResponse);
                    data.setCtr(ctr);
                    data.setCvr(cvr);
                    data.setWinPercentage(winPercentage);
                    data.setImpressionsWon(impressionsWon);
                    data.setTotalRevenue(totalRevenue);
                    data.setEcpm(ecpm);
                    data.setMediaSpend(mediaSpend);
                    data.setEpc(epc);
                    data.setTotalRpm(totalRpm);
                    data.setRoas(roas);
                    data.setRevenuePerConversion(revenuePerConversion);
                    data.setTotalEcpc(totalEcpc);
                    data.setTotalEcpa(totalEcpa);
                    data.setCompletionRate(completionRate);
                    data.setStartCount(startCount);
                    data.setPercent25(percent25);
                    data.setPercent50(percent50);
                    data.setCompleteCount(completeCount);
                    data.setPercent75(percent75);
                    data.setBidPublisher(bidPublisher);
                    data.setPlatformMargin(platformMargin);
                    data.setPlatformFee(platformFee);
                    data.setTotalSpend(totalSpend);
                    data.setPlatformEcpm(platformEcpm);
                    data.setMediaEcpm(mediaEcpm);
                    data.setPlatformSpend(platformSpend);
                    data.setExchange(exchange);

                    data.setCreatedAt(reportTime);
                    data.setUpdatedAt(ZonedDateTime.now(ZoneId.of("UTC")));
                    data.setDate(reportTime.toLocalDate());

                    kibanaFormulaArchiveRepository.save(data);
                }

                log.info("Saved archive for campaignId: {} and exchange: {}", campaignId, exchange);
            }
        }
    }
}