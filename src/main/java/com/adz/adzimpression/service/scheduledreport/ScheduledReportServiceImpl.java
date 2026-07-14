package com.adz.adzimpression.service.scheduledreport;

import com.adz.adzimpression.model.ReportSchedule;
import com.adz.adzimpression.model.ReportScheduleCampaign;
import com.adz.adzimpression.payload.onetimereport.CampaignReportDto;
import com.adz.adzimpression.payload.scheduledreport.ScheduledReportRequest;
import com.adz.adzimpression.payload.scheduledreport.ScheduledReportResponse;
import com.adz.adzimpression.repository.ReportScheduleCampaignRepository;
import com.adz.adzimpression.repository.ReportScheduleRepository;
import com.adz.adzimpression.repository.OneTimeReportRepository;
import jakarta.mail.internet.MimeMessage;
import com.adz.adzimpression.model.GeneratedReport;
import com.adz.adzimpression.repository.GeneratedReportRepository;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class ScheduledReportServiceImpl implements ScheduledReportService {

    private final ReportScheduleRepository scheduleRepository;
    private final ReportScheduleCampaignRepository scheduleCampaignRepository;
    private final OneTimeReportRepository oneTimeReportRepository;
    private final JavaMailSender mailSender;
    private final GeneratedReportRepository generatedReportRepository;

    public ScheduledReportServiceImpl(ReportScheduleRepository scheduleRepository,
                                      ReportScheduleCampaignRepository scheduleCampaignRepository,
                                      OneTimeReportRepository oneTimeReportRepository,
                                      JavaMailSender mailSender,
                                      GeneratedReportRepository generatedReportRepository) {
        this.scheduleRepository = scheduleRepository;
        this.scheduleCampaignRepository = scheduleCampaignRepository;
        this.oneTimeReportRepository = oneTimeReportRepository;
        this.mailSender = mailSender;
        this.generatedReportRepository = generatedReportRepository;
    }

    @Override
    public ScheduledReportResponse createSchedule(ScheduledReportRequest req, Long userId) {
        ReportSchedule schedule = new ReportSchedule();
        schedule.setUserId(userId);
        schedule.setName(req.getName());
        schedule.setReportType(req.getReportType());
        schedule.setDimension(req.getDimension());
        schedule.setInterval(req.getInterval());
        schedule.setDuration(req.getDuration());
        schedule.setRepeatType(req.getRepeatType());
        schedule.setStartDate(req.getStartDate());
        schedule.setStartTime(req.getStartTime());
        schedule.setEndDate(req.getEndDate());
        schedule.setStatus("ACTIVE");
        schedule.setEmails(req.getEmails() != null ? String.join(",", req.getEmails()) : null);
        schedule.setAdvertiserId(req.getAdvertiserId());
        schedule.setAccountId(req.getAccountId());
        schedule.setCreatedAt(LocalDateTime.now());

        schedule = scheduleRepository.save(schedule);

        // persist campaign scope
        if (req.getCampaignIds() != null) {
            for (Long cid : req.getCampaignIds()) {
                ReportScheduleCampaign sc = new ReportScheduleCampaign();
                sc.setScheduleId(schedule.getId());
                sc.setCampaignId(cid);
                scheduleCampaignRepository.save(sc);
            }
        }

        ScheduledReportResponse resp = new ScheduledReportResponse();
        resp.setId(schedule.getId());
        resp.setName(schedule.getName());
        resp.setReportType(schedule.getReportType());
        resp.setDimension(schedule.getDimension());
        resp.setInterval(schedule.getInterval());
        resp.setDuration(schedule.getDuration());
        resp.setRepeatType(schedule.getRepeatType());
        resp.setStartDate(schedule.getStartDate());
        resp.setStartTime(schedule.getStartTime());
        resp.setEndDate(schedule.getEndDate());
        resp.setStatus(schedule.getStatus());
        resp.setEmails(schedule.getEmails());
        resp.setAdvertiserId(schedule.getAdvertiserId());
        resp.setAccountId(schedule.getAccountId());
        resp.setCreatedAt(schedule.getCreatedAt());

        List<Long> cids = new ArrayList<>();
        if (req.getCampaignIds() != null) cids.addAll(req.getCampaignIds());
        resp.setCampaignIds(cids);

        return resp;
    }

    @Override
    public ScheduledReportResponse generateReportNow(Long scheduleId, Long userId) {
        ReportSchedule schedule = scheduleRepository.findById(scheduleId).orElse(null);
        if (schedule == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Schedule not found");
        }
        if (schedule.getUserId() == null || userId == null || !schedule.getUserId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied to this schedule");
        }

        // Collect campaign IDs
        List<ReportScheduleCampaign> scs = scheduleCampaignRepository.findByScheduleId(scheduleId);
        List<Integer> campaignIds = new ArrayList<>();
        for (ReportScheduleCampaign sc : scs) {
            if (sc.getCampaignId() != null) campaignIds.add(sc.getCampaignId().intValue());
        }

        if (campaignIds.isEmpty()) {
            log.warn("No campaign scopes found for schedule {}", scheduleId);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No campaigns assigned to schedule");
        }

        log.info("GENERATE: Starting report generation for schedule {}", scheduleId);
        String csvFilePath = null;
        String generationStatus = "FAILED";

        // Validate reportType and dimensionId, then execute unified query
        if (schedule.getReportType() != null && schedule.getDimension() != null) {
            switch (schedule.getReportType().intValue()) {
                case 1:
                    switch (schedule.getDimension().intValue()) {
                        case 1:
                            log.info("Executing query for Report Type 1, Dimension 1");
                            csvFilePath = executeReportQuery(schedule, campaignIds);
                            generationStatus = csvFilePath != null ? "SUCCESS" : "NO_DATA";
                            break;
                        case 2:
                            log.info("Executing query for Report Type 1, Dimension 2");
                            csvFilePath = executeReportQuery(schedule, campaignIds);
                            generationStatus = csvFilePath != null ? "SUCCESS" : "NO_DATA";
                            break;
                        default:
                            log.warn("Unknown Dimension ID for Report Type 1: {}", schedule.getDimension());
                            generationStatus = "INVALID_CONFIG";
                    }
                    break;
                case 2:
                    switch (schedule.getDimension().intValue()) {
                        case 1:
                            log.info("Executing query for Report Type 2, Dimension 1");
                            csvFilePath = executeReportQuery(schedule, campaignIds);
                            generationStatus = csvFilePath != null ? "SUCCESS" : "NO_DATA";
                            break;
                        default:
                            log.warn("Unknown Dimension ID for Report Type 2: {}", schedule.getDimension());
                            generationStatus = "INVALID_CONFIG";
                    }
                    break;
                default:
                    log.warn("Unknown Report Type ID: {}", schedule.getReportType());
                    generationStatus = "INVALID_CONFIG";
            }
        } else {
            log.warn("Schedule {} missing reportType or dimensionId", scheduleId);
            generationStatus = "INVALID_CONFIG";
        }

        // Send email if generation succeeded and recipients exist
        if ("SUCCESS".equals(generationStatus) && csvFilePath != null &&
            schedule.getEmails() != null && !schedule.getEmails().isBlank()) {
            String[] recipients = schedule.getEmails().split(",");
            log.info("EMAIL: Preparing to send to {} recipients: {}", recipients.length, schedule.getEmails());
            try {
                MimeMessage message = mailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(message, true);
                helper.setSubject("Scheduled Report: " + schedule.getName());
                helper.setText("Please find attached report: " + schedule.getName());
                helper.setTo(recipients);
                java.io.File file = new java.io.File(csvFilePath);
                if (file.exists()) {
                    helper.addAttachment(file.getName(), file);
                    log.info("EMAIL: Attached file {} ({} bytes)", file.getName(), file.length());
                } else {
                    log.warn("EMAIL: CSV file not found at {}", csvFilePath);
                }
                mailSender.send(message);
                log.info("EMAIL SENT: {} recipients for schedule {} - Subject: {}", recipients.length, scheduleId, schedule.getName());
            } catch (Exception e) {
                log.error("EMAIL FAILED: Could not send email for schedule {}: {}", scheduleId, e.getMessage(), e);
            }
        } else {
            if (!"SUCCESS".equals(generationStatus)) {
                log.warn("EMAIL SKIPPED: generation status={}, skipping email send for schedule {}", generationStatus, scheduleId);
            }
            if (schedule.getEmails() == null || schedule.getEmails().isBlank()) {
                log.warn("EMAIL SKIPPED: no recipients configured for schedule {}", scheduleId);
            }
            if (csvFilePath == null) {
                log.warn("EMAIL SKIPPED: no CSV file generated for schedule {}", scheduleId);
            }
        }

        // Save generated report record
        if (csvFilePath != null) {
            GeneratedReport generatedReport = new GeneratedReport();
            generatedReport.setScheduleId(scheduleId);
            generatedReport.setCsvFilePath(csvFilePath);
            generatedReport.setGeneratedTime(LocalDateTime.now());
            generatedReport.setStatus(generationStatus);
            generatedReportRepository.save(generatedReport);
            log.info("Saved GeneratedReport record for schedule {}", scheduleId);
        }

        // Build response
        ScheduledReportResponse resp = new ScheduledReportResponse();
        resp.setId(schedule.getId());
        resp.setName(schedule.getName());
        resp.setStatus(schedule.getStatus());
        resp.setStartDate(schedule.getStartDate());
        resp.setEndDate(schedule.getEndDate());
        resp.setRepeatType(schedule.getRepeatType());
        resp.setCreatedAt(schedule.getCreatedAt());
        resp.setRemainingReports(calculateRemainingOccurrences(schedule));

        List<Long> cids = new ArrayList<>();
        for (ReportScheduleCampaign sc : scs) cids.add(sc.getCampaignId());
        resp.setCampaignIds(cids);

        return resp;
    }


    private static class DateInterval {
        private final String start;
        private final String end;
        public DateInterval(String start, String end) {
            this.start = start;
            this.end = end;
        }
        public String getStart() { return start; }
        public String getEnd() { return end; }
    }

    private List<DateInterval> calculateIntervals(String startDateStr, String endDateStr, String interval) {
        List<DateInterval> intervals = new ArrayList<>();
        if (interval == null || interval.equalsIgnoreCase("Lifetime") || interval.isBlank()) {
            intervals.add(new DateInterval(startDateStr, endDateStr));
            return intervals;
        }

        try {
            java.time.LocalDate start = java.time.LocalDate.parse(startDateStr);
            java.time.LocalDate end = java.time.LocalDate.parse(endDateStr);
            java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ISO_LOCAL_DATE;

            if (start.isAfter(end)) {
                intervals.add(new DateInterval(startDateStr, endDateStr));
                return intervals;
            }

            if (interval.equalsIgnoreCase("Daily")) {
                java.time.LocalDate current = start;
                while (!current.isAfter(end)) {
                    intervals.add(new DateInterval(current.format(formatter), current.format(formatter)));
                    current = current.plusDays(1);
                }
            } else if (interval.equalsIgnoreCase("Weekly")) {
                java.time.LocalDate current = start;
                while (!current.isAfter(end)) {
                    java.time.LocalDate nextWeek = current.plusDays(6);
                    if (nextWeek.isAfter(end)) {
                        nextWeek = end;
                    }
                    intervals.add(new DateInterval(current.format(formatter), nextWeek.format(formatter)));
                    current = nextWeek.plusDays(1);
                }
            } else if (interval.equalsIgnoreCase("Monthly")) {
                java.time.LocalDate current = start;
                while (!current.isAfter(end)) {
                    java.time.LocalDate endOfMonth = current.withDayOfMonth(current.lengthOfMonth());
                    if (endOfMonth.isAfter(end)) {
                        endOfMonth = end;
                    }
                    intervals.add(new DateInterval(current.format(formatter), endOfMonth.format(formatter)));
                    current = endOfMonth.plusDays(1);
                }
            } else {
                intervals.add(new DateInterval(startDateStr, endDateStr));
            }
        } catch (Exception e) {
            log.error("Error calculating intervals", e);
            intervals.add(new DateInterval(startDateStr, endDateStr));
        }
        return intervals;
    }

    private String executeReportQuery(ReportSchedule schedule, List<Integer> campaignIds) {
        String csvFilePath = null;
        try {
            log.info("QUERY: Executing report query for schedule {}, campaigns: {}", schedule.getId(), campaignIds);
            
            java.time.LocalDate[] dateRange = getDateRangeForDuration(schedule.getDuration());
            String startDate = dateRange[0].toString();
            String endDate = dateRange[1].toString();

            log.info("QUERY: Calculated dynamic date range: {} to {} (duration: {})", startDate, endDate, schedule.getDuration());

            List<DateInterval> intervals = calculateIntervals(startDate, endDate, schedule.getInterval());
            List<CampaignReportDto> reportData = new ArrayList<>();

            for (DateInterval interval : intervals) {
                List<Object[]> rawResults = oneTimeReportRepository.getCampaignReportData(
                        campaignIds, interval.getStart(), interval.getEnd());
                
                List<CampaignReportDto> results = new ArrayList<>();
                if (!rawResults.isEmpty()) {
                    results = mapResultsToDtos(rawResults);
                    try {
                        java.time.LocalDate intervalDate = java.time.LocalDate.parse(interval.getStart());
                        for (CampaignReportDto dto : results) {
                            dto.setDate(intervalDate);
                        }
                    } catch (Exception ex) {
                        // ignore
                    }
                }
                reportData.addAll(results);
            }

            if (reportData.isEmpty()) {
                log.warn("QUERY: No data returned for schedule {}, generating empty CSV.", schedule.getId());
            } else {
                log.info("QUERY: Mapped {} rows to DTOs across {} intervals", reportData.size(), intervals.size());
            }

            // Generate CSV and save
            csvFilePath = com.adz.adzimpression.util.CsvConverter.saveCampaignReportCsv(
                    reportData, buildOneTimeReportEntity(schedule), "reports");

            log.info("CSV: Report generated successfully at: {}", csvFilePath);

        } catch (Exception ex) {
            log.error("QUERY ERROR for schedule {}: {}", schedule.getId(), ex.getMessage(), ex);
        }

        return csvFilePath;
    }

    private java.time.LocalDate[] getDateRangeForDuration(String duration) {
        // Calculate dates relative to Asia/Kolkata
        java.time.ZoneId etZoneId = java.time.ZoneId.of("Asia/Kolkata");
        java.time.LocalDate today = java.time.LocalDate.now(etZoneId);
        java.time.LocalDate start = today.minusDays(1);
        java.time.LocalDate end = today.minusDays(1);

        if (duration == null || duration.isBlank()) {
            return new java.time.LocalDate[]{start, end};
        }

        String d = duration.trim().toLowerCase();
        switch (d) {
            case "previous day":
            case "yesterday":
                start = today.minusDays(1);
                end = today.minusDays(1);
                break;
            case "previous week":
                java.time.LocalDate lastWeek = today.minusWeeks(1);
                start = lastWeek.with(java.time.DayOfWeek.MONDAY);
                end = lastWeek.with(java.time.DayOfWeek.SUNDAY);
                break;
            case "previous month":
                java.time.LocalDate lastMonth = today.minusMonths(1);
                start = lastMonth.withDayOfMonth(1);
                end = lastMonth.with(java.time.temporal.TemporalAdjusters.lastDayOfMonth());
                break;
            case "last 7 days":
                start = today.minusDays(7);
                end = today.minusDays(1);
                break;
            case "last 14 days":
                start = today.minusDays(14);
                end = today.minusDays(1);
                break;
            case "last 30 days":
                start = today.minusDays(30);
                end = today.minusDays(1);
                break;
            case "last 31 days":
                start = today.minusDays(31);
                end = today.minusDays(1);
                break;
            case "last 90 days":
                start = today.minusDays(90);
                end = today.minusDays(1);
                break;
            case "week to date":
                start = today.with(java.time.DayOfWeek.MONDAY);
                end = today.minusDays(1);
                if (start.isAfter(end)) {
                    start = end;
                }
                break;
            case "month to date":
                start = today.withDayOfMonth(1);
                end = today.minusDays(1);
                if (start.isAfter(end)) {
                    start = end;
                }
                break;
            default:
                start = today.minusDays(1);
                end = today.minusDays(1);
                break;
        }
        return new java.time.LocalDate[]{start, end};
    }


    private List<CampaignReportDto> mapResultsToDtos(List<Object[]> rawResults) {
        List<CampaignReportDto> dtos = new ArrayList<>();
        for (Object[] row : rawResults) {
            CampaignReportDto dto = new CampaignReportDto();

            // Handle date conversion from various JDBC types
            Object col0 = row[0];
            java.time.LocalDate date = null;
            if (col0 != null) {
                if (col0 instanceof java.time.LocalDate) {
                    date = (java.time.LocalDate) col0;
                } else if (col0 instanceof java.sql.Date) {
                    date = ((java.sql.Date) col0).toLocalDate();
                } else if (col0 instanceof java.sql.Timestamp) {
                    date = ((java.sql.Timestamp) col0).toLocalDateTime().toLocalDate();
                } else {
                    try {
                        date = java.time.LocalDate.parse(col0.toString());
                    } catch (Exception ignored) {
                    }
                }
            }
            dto.setDate(date);
            dto.setName((String) row[1]);
            dto.setStatus((String) row[2]);
            dto.setTotalBudget(row[3] != null ? ((Number) row[3]).doubleValue() : null);
            dto.setPrice(row[4] != null ? ((Number) row[4]).doubleValue() : null);
            dto.setCampaignType((String) row[5]);
            dto.setTargetCpc(row[6] != null ? ((Number) row[6]).doubleValue() : null);
            dto.setActualPrice(row[7] != null ? ((Number) row[7]).doubleValue() : null);
            dto.setTotalClicks(row[8] != null ? ((Number) row[8]).intValue() : null);
            dto.setTotalResponse(row[9] != null ? ((Number) row[9]).intValue() : null);
            dto.setImpressionsWon(row[10] != null ? ((Number) row[10]).doubleValue() : null);
            dto.setWinRate(row[11] != null ? ((Number) row[11]).doubleValue() : null);
            dto.setCampaignId(row[12] != null ? ((Number) row[12]).longValue() : null);
            dto.setTotalSpend(row[13] != null ? ((Number) row[13]).doubleValue() : null);
            dto.setActivateTime(toLocalDateTime(row[14]));
            dto.setExpireTime(toLocalDateTime(row[15]));
            dto.setCreatedUserId(row[16] != null ? ((Number) row[16]).longValue() : null);

            dtos.add(dto);
        }
        return dtos;
    }


    private java.time.LocalDateTime toLocalDateTime(Object col) {
        if (col == null) return null;
        if (col instanceof java.time.LocalDateTime) {
            return (java.time.LocalDateTime) col;
        }
        if (col instanceof java.sql.Timestamp) {
            return ((java.sql.Timestamp) col).toLocalDateTime();
        }
        if (col instanceof java.time.LocalDate) {
            return ((java.time.LocalDate) col).atStartOfDay();
        }
        if (col instanceof java.sql.Date) {
            return ((java.sql.Date) col).toLocalDate().atStartOfDay();
        }
        if (col instanceof java.util.Date) {
            return java.time.LocalDateTime.ofInstant(
                    ((java.util.Date) col).toInstant(), java.time.ZoneId.systemDefault());
        }
        try {
            return java.time.LocalDateTime.parse(col.toString());
        } catch (Exception ignored) {
            return null;
        }
    }

    /**
     * Builds a temporary OneTimeReport entity for passing to CsvConverter (for filename generation).
     */
    private com.adz.adzimpression.model.OneTimeReport buildOneTimeReportEntity(ReportSchedule schedule) {
        com.adz.adzimpression.model.OneTimeReport entity = new com.adz.adzimpression.model.OneTimeReport();
        entity.setReportName(schedule.getName());
        entity.setReportTypeId(schedule.getReportType());
        entity.setDimensionsId(schedule.getDimension());
        entity.setInterval(schedule.getInterval());
        entity.setStatus("GENERATED");
        return entity;
    }

    private Integer calculateRemainingOccurrences(ReportSchedule schedule) {
        if (schedule.getEndDate() == null) return null;
        java.time.LocalDate from = java.time.LocalDate.now();
        if (schedule.getStartDate() != null && schedule.getStartDate().isAfter(from)) {
            from = schedule.getStartDate();
        }
        java.time.LocalDate to = schedule.getEndDate();
        if (from.isAfter(to)) return 0;

        String repeat = schedule.getRepeatType() != null ? schedule.getRepeatType().toLowerCase() : "daily";
        switch (repeat) {
            case "daily":
                return (int) (java.time.temporal.ChronoUnit.DAYS.between(from, to) + 1);
            case "weekly":
                return (int) (java.time.temporal.ChronoUnit.WEEKS.between(from, to) + 1);
            case "monthly":
                return (int) (java.time.temporal.ChronoUnit.MONTHS.between(from.withDayOfMonth(1), to.withDayOfMonth(1)) + 1);
            default:
                return (int) (java.time.temporal.ChronoUnit.DAYS.between(from, to) + 1);
        }
    }

    @Override
    public List<ScheduledReportResponse> getSchedulesByUser(Long userId) {
        List<ReportSchedule> schedules = scheduleRepository.findByUserIdOrderByCreatedAtDesc(userId);
        List<ScheduledReportResponse> out = new ArrayList<>();
        for (ReportSchedule s : schedules) {
            ScheduledReportResponse r = new ScheduledReportResponse();
            r.setId(s.getId());
            r.setName(s.getName());
            r.setReportType(s.getReportType());
            r.setDimension(s.getDimension());
            r.setInterval(s.getInterval());
            r.setDuration(s.getDuration());
            r.setRepeatType(s.getRepeatType());
            r.setStartDate(s.getStartDate());
            r.setStartTime(s.getStartTime());
            r.setEndDate(s.getEndDate());
            r.setStatus(s.getStatus());
            r.setEmails(s.getEmails());
            r.setAdvertiserId(s.getAdvertiserId());
            r.setAccountId(s.getAccountId());
            r.setCreatedAt(s.getCreatedAt());

            // fetch campaigns
            List<ReportScheduleCampaign> scs = scheduleCampaignRepository.findByScheduleId(s.getId());
            List<Long> cids = new ArrayList<>();
            for (ReportScheduleCampaign sc : scs) cids.add(sc.getCampaignId());
            r.setCampaignIds(cids);
            r.setRemainingReports(calculateRemainingOccurrences(s));

            out.add(r);
        }
        return out;
    }

    @Override
    public ScheduledReportResponse updateStatus(Long scheduleId, Integer status, Long userId) {
        ReportSchedule schedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Schedule not found"));
        
        if (!schedule.getUserId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
        }
        
        if (status != null) {
            if (status == 1) {
                schedule.setStatus("ACTIVE");
            } else if (status == 0) {
                schedule.setStatus("PAUSE");
            } else {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid status value. Use 1 for active, 0 for pause.");
            }
            schedule = scheduleRepository.save(schedule);
        }
        
        ScheduledReportResponse resp = new ScheduledReportResponse();
        resp.setId(schedule.getId());
        resp.setName(schedule.getName());
        resp.setReportType(schedule.getReportType());
        resp.setDimension(schedule.getDimension());
        resp.setInterval(schedule.getInterval());
        resp.setDuration(schedule.getDuration());
        resp.setRepeatType(schedule.getRepeatType());
        resp.setStartDate(schedule.getStartDate());
        resp.setStartTime(schedule.getStartTime());
        resp.setEndDate(schedule.getEndDate());
        resp.setStatus(schedule.getStatus());
        resp.setEmails(schedule.getEmails());
        resp.setAdvertiserId(schedule.getAdvertiserId());
        resp.setAccountId(schedule.getAccountId());
        resp.setCreatedAt(schedule.getCreatedAt());

        List<ReportScheduleCampaign> scs = scheduleCampaignRepository.findByScheduleId(schedule.getId());
        List<Long> cids = new ArrayList<>();
        for (ReportScheduleCampaign sc : scs) cids.add(sc.getCampaignId());
        resp.setCampaignIds(cids);
        resp.setRemainingReports(calculateRemainingOccurrences(schedule));

        return resp;
    }
}

