package com.adz.adzimpression.service.onetimereportservice;

import com.adz.adzimpression.model.OneTimeReport;
import com.adz.adzimpression.repository.OneTimeReportRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Component
public class ScheduledReportCleanup {

    private final OneTimeReportRepository oneTimeReportRepository;

    public ScheduledReportCleanup(OneTimeReportRepository oneTimeReportRepository) {
        this.oneTimeReportRepository = oneTimeReportRepository;
    }

//    @Scheduled(cron = "0 0 1 * * *")
    public void cleanupExpiredReports() {
        log.info("Scheduled cleanup: checking for expired reports...");
        LocalDateTime now = LocalDateTime.now();
        List<OneTimeReport> expired = oneTimeReportRepository.findByExpireTimeBeforeAndStatusNot(now, "EXPIRED");
        for (OneTimeReport report : expired) {
            try {
                String path = report.getCsvFilePath();
                if (path != null && !path.isBlank()) {
                    File f = new File(path);
                    if (f.exists()) {
                        if (f.delete()) {
                            log.info("Deleted expired report file: {}", path);
                        } else {
                            log.warn("Failed to delete expired report file: {}", path);
                        }
                    }
                }
            } catch (Exception e) {
                log.error("Error deleting report file for id {}", report.getId(), e);
            }

            report.setStatus("EXPIRED");
            report.setCsvFilePath(null);
            oneTimeReportRepository.save(report);
        }

        log.info("Scheduled cleanup: completed. Expired count={}", expired.size());
    }
}

