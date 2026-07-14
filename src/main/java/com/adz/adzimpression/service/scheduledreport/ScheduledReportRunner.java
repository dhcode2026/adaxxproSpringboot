package com.adz.adzimpression.service.scheduledreport;

import com.adz.adzimpression.model.ReportSchedule;
import com.adz.adzimpression.repository.ReportScheduleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;


@Component
@ConditionalOnProperty(name = "scheduled.enabled", havingValue = "true")
public class ScheduledReportRunner {

    private static final Logger log = LoggerFactory.getLogger(ScheduledReportRunner.class);

    private final ReportScheduleRepository scheduleRepository;
    private final ScheduledReportService scheduledReportService;

    @Autowired
    public ScheduledReportRunner(ReportScheduleRepository scheduleRepository, ScheduledReportService scheduledReportService) {
        this.scheduleRepository = scheduleRepository;
        this.scheduledReportService = scheduledReportService;
    }

    // run every minute
    @Scheduled(cron = "0 * * * * *")
    public void runDueSchedules() {
        List<ReportSchedule> activeSchedules = scheduleRepository.findByStatus("ACTIVE");
        LocalTime now = LocalTime.now();
        String nowHm = now.format(DateTimeFormatter.ofPattern("HH:mm"));
        log.info("=== Scheduler tick: checking {} active schedules at {}", activeSchedules.size(), nowHm);

        for (ReportSchedule s : activeSchedules) {
            try {
                if (s.getStartTime() == null) continue;
                String configuredTime = s.getStartTime();
                if (!configuredTime.equals(nowHm)) {
                    log.debug("Schedule {} configured for {} (current {})", s.getId(), configuredTime, nowHm);
                    continue;
                }
                log.info(">>> Schedule {} TIME MATCH: {} == {}", s.getId(), configuredTime, nowHm);

                // check date window
                java.time.LocalDate today = java.time.LocalDate.now();
                if (s.getStartDate() != null && s.getStartDate().isAfter(today)) {
                    log.warn("Schedule {} startDate {} is AFTER today {}", s.getId(), s.getStartDate(), today);
                    continue;
                }
                if (s.getEndDate() != null && s.getEndDate().isBefore(today)) {
                    log.warn("Schedule {} endDate {} is BEFORE today {}", s.getId(), s.getEndDate(), today);
                    continue;
                }
                log.info(">>> Schedule {} DATE WINDOW OK", s.getId());

                String repeat = s.getRepeatType() != null ? s.getRepeatType().toLowerCase() : "daily";
                boolean shouldRun = false;
                switch (repeat) {
                    case "daily":
                        shouldRun = true;
                        log.info(">>> Schedule {} DAILY - shouldRun=true", s.getId());
                        break;
                    case "weekly":
                        java.time.LocalDate refDateW = s.getStartDate() != null ? s.getStartDate() : (s.getCreatedAt() != null ? s.getCreatedAt().toLocalDate() : today);
                        java.time.DayOfWeek dow = refDateW.getDayOfWeek();
                        java.time.DayOfWeek todayDow = today.getDayOfWeek();
                        if (todayDow == dow) {
                            shouldRun = true;
                            log.info(">>> Schedule {} WEEKLY MATCH: dow={}, today={}", s.getId(), dow, todayDow);
                        }
                        break;
                    case "monthly":
                        java.time.LocalDate refDateM = s.getStartDate() != null ? s.getStartDate() : (s.getCreatedAt() != null ? s.getCreatedAt().toLocalDate() : today);
                        int dom = refDateM.getDayOfMonth();
                        int todayDom = today.getDayOfMonth();
                        if (todayDom == dom) {
                            shouldRun = true;
                            log.info(">>> Schedule {} MONTHLY MATCH: dom={}, today={}", s.getId(), dom, todayDom);
                        }
                        break;
                    default:
                        shouldRun = true;
                }

                log.info(">>> Schedule {} repeat={} shouldRun={}", s.getId(), repeat, shouldRun);
                if (shouldRun) {
                    log.info(">>> CALLING generateReportNow for schedule {} (user={})", s.getId(), s.getUserId());
                    // trigger generation; use schedule.userId as owner
                    scheduledReportService.generateReportNow(s.getId(), s.getUserId());
                    log.info(">>> generateReportNow returned for schedule {}", s.getId());
                }

            } catch (Exception ex) {
                log.error("FAILED to run schedule {}: {}", s.getId(), ex.getMessage(), ex);
            }
        }
        log.info("=== Scheduler tick completed");
    }
}

