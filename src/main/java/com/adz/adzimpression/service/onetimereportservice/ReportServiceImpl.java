package com.adz.adzimpression.service.onetimereportservice;

import com.adz.adzimpression.model.OneTimeReport;
import com.adz.adzimpression.payload.onetimereport.ApiRequestReport;
import com.adz.adzimpression.payload.onetimereport.CampaignReportDto;
import com.adz.adzimpression.payload.onetimereport.CreativeReportDto;
import com.adz.adzimpression.payload.onetimereport.AdsSizeReportDto;
import com.adz.adzimpression.payload.onetimereport.CountryReportDto;
import com.adz.adzimpression.payload.onetimereport.CityReportDto;
import com.adz.adzimpression.payload.onetimereport.DeviceTypeReportDto;
import com.adz.adzimpression.payload.onetimereport.OneTimeReportResponse;
import com.adz.adzimpression.repository.OneTimeReportRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Slf4j
@Service
public class ReportServiceImpl implements ReportService {

    private final OneTimeReportRepository oneTimeReportRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private static final String REPORTS_FOLDER = "reports";

    public ReportServiceImpl(OneTimeReportRepository oneTimeReportRepository) {
        this.oneTimeReportRepository = oneTimeReportRepository;
    }

    @Override
    public Path getReportFilePath(Long reportId, Long userId) {
        java.util.Optional<com.adz.adzimpression.model.OneTimeReport> opt = oneTimeReportRepository.findById(reportId);
        if (opt.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Report not found");
        }
        com.adz.adzimpression.model.OneTimeReport r = opt.get();

        if (r.getUserId() == null || userId == null || !r.getUserId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied to this report");
        }
        if (r.getCsvFilePath() == null || r.getCsvFilePath().isBlank()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Report CSV not generated");
        }
        Path p = Paths.get(r.getCsvFilePath());
        if (!Files.exists(p)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Report file not found");
        }
        return p;
    }

    @Override
    public String processReport(ApiRequestReport reportDto, Long userId) {

        OneTimeReport entity = new OneTimeReport();
        entity.setReportName(reportDto.getName());
        entity.setReportTypeId(reportDto.getReportTypeId());
        entity.setDimensionsId(reportDto.getDimensionsId());
        entity.setConversionPixels(reportDto.getConversionPixels());
        entity.setInterval(reportDto.getInterval());
        entity.setScopeType(reportDto.getScopeType());

        if (reportDto.getScopes() != null) {
            String scopesStr = reportDto.getScopes().stream()
                    .map(Object::toString)
                    .collect(Collectors.joining(","));
            entity.setScopes(scopesStr);
        }

        if (userId != null) {
            entity.setUserId(userId);
        }
        entity.setCreatedTime(LocalDateTime.now());
        entity.setExpireTime(entity.getCreatedTime().plusDays(7));

        entity.setCsvFilePath(null);
        entity.setStatus("CREATED");

        try {
            String payloadJson = objectMapper.writeValueAsString(reportDto);
            entity.setRequestPayload(payloadJson);
        } catch (JsonProcessingException e) {

            entity.setRequestPayload(reportDto.toString());
        }

        oneTimeReportRepository.save(entity);

        // Execute campaign report query based on reportTypeId and dimensionId
        if (reportDto.getReportTypeId() != null && reportDto.getDimensionId() != null) {
            switch (reportDto.getReportTypeId().intValue()) {
                case 1:
                    switch (reportDto.getDimensionId().intValue()) {
                        case 1:
                            log.info("Executing query for Report Type 1, Dimension 1");
                            executeReportQuery(reportDto, entity);
                            break;
                        case 2:
                            log.info("Executing query for Report Type 1, Dimension 2");
                            executeCreativeReportQuery(reportDto, entity);
                            break;
                        case 3:
                            log.info("Executing query for Report Type 1, Dimension 3");
                            executeAdsSizeReportQuery(reportDto, entity);
                            break;
                        default:
                            log.warn("Unknown Dimension ID for Report Type 1: {}", reportDto.getDimensionId());
                    }
                    break;
                case 2:
                    switch (reportDto.getDimensionId().intValue()) {
                        case 1:
                            log.info("Executing query for Report Type 2, Dimension 1");
                            executeReportQuery(reportDto, entity);
                            break;
                        default:
                            log.warn("Unknown Dimension ID for Report Type 2: {}", reportDto.getDimensionId());
                    }
                    break;
                case 3:
                    switch (reportDto.getDimensionId().intValue()) {
                        case 14:
                            log.info("Executing query for Report Type 3, Dimension 14");
                            executeCountryReportQuery(reportDto, entity);
                            break;
                        case 15:
                            log.info("Executing query for Report Type 3, Dimension 15");
                            executeCityReportQuery(reportDto, entity);
                            break;
                        default:
                            log.warn("Unknown Dimension ID for Report Type 3: {}", reportDto.getDimensionId());
                    }
                    break;
                case 4:
                    switch (reportDto.getDimensionId().intValue()) {
                        case 24:
                            log.info("Executing query for Report Type 4, Dimension 24");
                            executeDeviceTypeReportQuery(reportDto, entity);
                            break;
                        default:
                            log.warn("Unknown Dimension ID for Report Type 4: {}", reportDto.getDimensionId());
                    }
                    break;
                default:
                    log.warn("Unknown Report Type ID: {}", reportDto.getReportTypeId());
            }
        }
        return entity.getCsvFilePath();
    }

    @Override

    public Page<OneTimeReportResponse> getReportsByUser(Long userId, int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        if (userId == null) {
            return Page.empty(pageable);
        }

        Page<OneTimeReport> reports =
                oneTimeReportRepository.findByUserIdOrderByCreatedTimeDesc(userId, pageable);

        return reports.map(r -> new OneTimeReportResponse(
                r.getId(),
                r.getReportName(),
                r.getCreatedTime(),
                r.getExpireTime(),
                r.getStatus(),
                r.getCsvFilePath()
        ));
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

    private void executeReportQuery(ApiRequestReport reportDto, OneTimeReport entity) {
        try {
            if (reportDto.getScopes() == null || reportDto.getScopes().isEmpty()) {
                log.warn("No scopes/campaign IDs provided in report request");
                entity.setStatus("FAILED");
                oneTimeReportRepository.save(entity);
                return;
            }
            if (reportDto.getStartDate() == null || reportDto.getEndDate() == null) {
                log.warn("Start date or end date is missing in report request");
                entity.setStatus("FAILED");
                oneTimeReportRepository.save(entity);
                return;
            }

            List<CampaignReportDto> allResults = new ArrayList<>();
            List<DateInterval> intervals = calculateIntervals(reportDto.getStartDate(), reportDto.getEndDate(), entity.getInterval());

            for (DateInterval interval : intervals) {
                // Execute campaign report query
                List<Object[]> rawResults = oneTimeReportRepository.getCampaignReportData(
                        reportDto.getScopes(),
                        interval.getStart(),
                        interval.getEnd()
                );

                List<CampaignReportDto> results = mapResultsToDtos(rawResults);
                
                try {
                    java.time.LocalDate intervalDate = java.time.LocalDate.parse(interval.getStart());
                    for (CampaignReportDto dto : results) {
                        dto.setDate(intervalDate);
                    }
                } catch (Exception ex) {
                    // ignore
                }

                allResults.addAll(results);
            }

            log.info("Campaign report query executed successfully. Returned {} rows", allResults.size());

            // Log the results for verification
            for (CampaignReportDto result : allResults) {
                log.debug("Campaign Report: date={}, name={}, totalBudget={}, totalClicks={}, winRate={}",
                        result.getDate(), result.getName(), result.getTotalBudget(),
                        result.getTotalClicks(), result.getWinRate());
            }

            String csvFilePath = com.adz.adzimpression.util.CsvConverter.saveCampaignReportCsv(allResults, entity, REPORTS_FOLDER);
            entity.setCsvFilePath(csvFilePath);
            entity.setStatus("GENERATED");
            oneTimeReportRepository.save(entity);
            log.info("CSV report saved to: {}", csvFilePath);

        } catch (Exception e) {
            log.error("Error executing campaign report query", e);
            entity.setStatus("FAILED");
            oneTimeReportRepository.save(entity);
        }
    }

    private Object getSafely(Object[] row, int index) {
        if (row != null && index < row.length) {
            return row[index];
        }
        return null;
    }

    private Double toDoubleSafe(Object obj) {
        if (obj == null) return null;
        if (obj instanceof Number) return ((Number) obj).doubleValue();
        try {
            return Double.parseDouble(obj.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Integer toIntegerSafe(Object obj) {
        if (obj == null) return null;
        if (obj instanceof Number) return ((Number) obj).intValue();
        try {
            return (int) Double.parseDouble(obj.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Long toLongSafe(Object obj) {
        if (obj == null) return null;
        if (obj instanceof Number) return ((Number) obj).longValue();
        try {
            return (long) Double.parseDouble(obj.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private List<CampaignReportDto> mapResultsToDtos(List<Object[]> rawResults) {
        List<CampaignReportDto> dtos = new ArrayList<>();

        for (Object[] row : rawResults) {
            CampaignReportDto dto = new CampaignReportDto();

            dto.setCampaignId(toLongSafe(getSafely(row, 0))); // a.id
            dto.setName(getSafely(row, 1) != null ? getSafely(row, 1).toString() : null); // a.name
            dto.setCampaignType(getSafely(row, 2) != null ? getSafely(row, 2).toString() : null); // a.ad_domain
            dto.setStatus(getSafely(row, 3) != null ? getSafely(row, 3).toString() : null); // a.page_position
            dto.setImpressionsWon(toDoubleSafe(getSafely(row, 4))); // b.impressions_won
            dto.setTotalClicks(toIntegerSafe(getSafely(row, 5))); // b.total_clicks
            dto.setWinRate(toDoubleSafe(getSafely(row, 6))); // b.ctr
            dto.setTotalSpend(toDoubleSafe(getSafely(row, 7))); // b.total_spend
            dto.setTotalBudget(toDoubleSafe(getSafely(row, 8))); // c.media_spend
            dto.setPrice(toDoubleSafe(getSafely(row, 9))); // b.conversion

            // Not returned by native query:
            dto.setDate(null);
            dto.setTargetCpc(null);
            dto.setActualPrice(null);
            dto.setTotalResponse(null);
            dto.setActivateTime(null);
            dto.setExpireTime(null);
            dto.setCreatedUserId(null);

            dtos.add(dto);
        }

        return dtos;
    }

    private java.time.LocalDateTime toLocalDateTime(Object col) {
        if (col == null) {
            return null;
        }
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
            return java.time.LocalDateTime.ofInstant(((java.util.Date) col).toInstant(), java.time.ZoneId.systemDefault());
        }
        try {
            return java.time.LocalDateTime.parse(col.toString());
        } catch (Exception ex) {
            log.warn("Unable to parse LocalDateTime from column value: {} (type: {})", col, col.getClass());
            return null;
        }
    }

    private void executeCreativeReportQuery(ApiRequestReport reportDto, OneTimeReport entity) {
        try {
            if (reportDto.getScopes() == null || reportDto.getScopes().isEmpty()) {
                log.warn("No scopes/campaign IDs provided in creative report request");
                entity.setStatus("FAILED");
                oneTimeReportRepository.save(entity);
                return;
            }
            if (reportDto.getStartDate() == null || reportDto.getEndDate() == null) {
                log.warn("Start date or end date is missing in creative report request");
                entity.setStatus("FAILED");
                oneTimeReportRepository.save(entity);
                return;
            }

            List<CreativeReportDto> allResults = new ArrayList<>();
            List<DateInterval> intervals = calculateIntervals(reportDto.getStartDate(), reportDto.getEndDate(), entity.getInterval());

            for (DateInterval interval : intervals) {
                // Execute creative report query
                List<Object[]> rawResults = oneTimeReportRepository.getCreativeReportData(
                        reportDto.getScopes(),
                        interval.getStart(),
                        interval.getEnd()
                );

                List<CreativeReportDto> results = mapCreativeResultsToDtos(rawResults);
                
                try {
                    java.time.LocalDate intervalDate = java.time.LocalDate.parse(interval.getStart());
                    for (CreativeReportDto dto : results) {
                        dto.setDate(intervalDate);
                    }
                } catch (Exception ex) {
                    // ignore
                }

                allResults.addAll(results);
            }

            log.info("Creative report query executed successfully. Returned {} rows", allResults.size());

            String csvFilePath = com.adz.adzimpression.util.CsvConverter.saveCreativeReportCsv(allResults, entity, REPORTS_FOLDER);
            entity.setCsvFilePath(csvFilePath);
            entity.setStatus("GENERATED");
            oneTimeReportRepository.save(entity);
            log.info("CSV creative report saved to: {}", csvFilePath);

        } catch (Exception e) {
            log.error("Error executing creative report query", e);
            entity.setStatus("FAILED");
            oneTimeReportRepository.save(entity);
        }
    }

    private List<CreativeReportDto> mapCreativeResultsToDtos(List<Object[]> rawResults) {
        List<CreativeReportDto> dtos = new ArrayList<>();

        for (Object[] row : rawResults) {
            CreativeReportDto dto = new CreativeReportDto();

            dto.setCampaignId(toLongSafe(getSafely(row, 0)));
            dto.setCreativesId(toLongSafe(getSafely(row, 1)));
            dto.setName(getSafely(row, 2) != null ? getSafely(row, 2).toString() : null);
            dto.setCreativeType(getSafely(row, 3) != null ? getSafely(row, 3).toString() : null);
            dto.setKibanaTotalWin(toDoubleSafe(getSafely(row, 4)));
            dto.setStartCountSum(toLongSafe(getSafely(row, 5)));
            dto.setPercent25Sum(toLongSafe(getSafely(row, 6)));
            dto.setPercent50Sum(toLongSafe(getSafely(row, 7)));
            dto.setPercent75Sum(toLongSafe(getSafely(row, 8)));
            dto.setCompleteCountSum(toLongSafe(getSafely(row, 9)));
            dto.setMediaSpend(toDoubleSafe(getSafely(row, 10)));
            dto.setConversion(toDoubleSafe(getSafely(row, 11)));
            dto.setFormulaTotalWin(toDoubleSafe(getSafely(row, 12)));
            dto.setTotalClicks(toLongSafe(getSafely(row, 13)));
            dto.setImpressionsWon(toDoubleSafe(getSafely(row, 14)));

            dtos.add(dto);
        }

        return dtos;
    }
    private void executeAdsSizeReportQuery(ApiRequestReport reportDto, OneTimeReport entity) {
        try {
            if (reportDto.getScopes() == null || reportDto.getScopes().isEmpty()) {
                log.warn("No scopes/campaign IDs provided in ads size report request");
                entity.setStatus("FAILED");
                oneTimeReportRepository.save(entity);
                return;
            }
            if (reportDto.getStartDate() == null || reportDto.getEndDate() == null) {
                log.warn("Start date or end date is missing in ads size report request");
                entity.setStatus("FAILED");
                oneTimeReportRepository.save(entity);
                return;
            }

            List<AdsSizeReportDto> allResults = new ArrayList<>();
            List<DateInterval> intervals = calculateIntervals(reportDto.getStartDate(), reportDto.getEndDate(), entity.getInterval());

            for (DateInterval interval : intervals) {
                // Execute ads size report query
                List<Object[]> rawResults = oneTimeReportRepository.getAdsSizeReportData(
                        reportDto.getScopes(),
                        interval.getStart(),
                        interval.getEnd()
                );

                List<AdsSizeReportDto> results = mapAdsSizeResultsToDtos(rawResults);
                
                try {
                    java.time.LocalDate intervalDate = java.time.LocalDate.parse(interval.getStart());
                    for (AdsSizeReportDto dto : results) {
                        dto.setDate(intervalDate);
                    }
                } catch (Exception ex) {
                    // ignore
                }

                allResults.addAll(results);
            }

            log.info("Ads size report query executed successfully. Returned {} rows", allResults.size());

            String csvFilePath = com.adz.adzimpression.util.CsvConverter.saveAdsSizeReportCsv(allResults, entity, REPORTS_FOLDER);
            entity.setCsvFilePath(csvFilePath);
            entity.setStatus("GENERATED");
            oneTimeReportRepository.save(entity);
            log.info("CSV ads size report saved to: {}", csvFilePath);

        } catch (Exception e) {
            log.error("Error executing ads size report query", e);
            entity.setStatus("FAILED");
            oneTimeReportRepository.save(entity);
        }
    }

    private List<AdsSizeReportDto> mapAdsSizeResultsToDtos(List<Object[]> rawResults) {
        List<AdsSizeReportDto> dtos = new ArrayList<>();

        for (Object[] row : rawResults) {
            AdsSizeReportDto dto = new AdsSizeReportDto();

            dto.setCampaignId(toLongSafe(getSafely(row, 0)));
            dto.setCreativesId(toLongSafe(getSafely(row, 1)));
            dto.setName(getSafely(row, 2) != null ? getSafely(row, 2).toString() : null);
            dto.setCreativeType(getSafely(row, 3) != null ? getSafely(row, 3).toString() : null);
            dto.setBannerHeight(toIntegerSafe(getSafely(row, 4)));
            dto.setBannerWidth(toIntegerSafe(getSafely(row, 5)));
            dto.setVastVideoHeight(toIntegerSafe(getSafely(row, 6)));
            dto.setVastVideoWidth(toIntegerSafe(getSafely(row, 7)));
            dto.setKibanaTotalWin(toDoubleSafe(getSafely(row, 8)));
            dto.setStartCountSum(toLongSafe(getSafely(row, 9)));
            dto.setPercent25Sum(toLongSafe(getSafely(row, 10)));
            dto.setPercent50Sum(toLongSafe(getSafely(row, 11)));
            dto.setPercent75Sum(toLongSafe(getSafely(row, 12)));
            dto.setCompleteCountSum(toLongSafe(getSafely(row, 13)));
            dto.setMediaSpend(toDoubleSafe(getSafely(row, 14)));
            dto.setConversion(toDoubleSafe(getSafely(row, 15)));
            dto.setFormulaTotalWin(toDoubleSafe(getSafely(row, 16)));
            dto.setTotalClicks(toLongSafe(getSafely(row, 17)));
            dto.setImpressionsWon(toDoubleSafe(getSafely(row, 18)));

            dtos.add(dto);
        }

        return dtos;
    }

    private void executeCountryReportQuery(ApiRequestReport reportDto, OneTimeReport entity) {
        try {
            if (reportDto.getScopes() == null || reportDto.getScopes().isEmpty()) {
                log.warn("No scopes/campaign IDs provided in country report request");
                entity.setStatus("FAILED");
                oneTimeReportRepository.save(entity);
                return;
            }
            if (reportDto.getStartDate() == null || reportDto.getEndDate() == null) {
                log.warn("Start date or end date is missing in country report request");
                entity.setStatus("FAILED");
                oneTimeReportRepository.save(entity);
                return;
            }

            List<CountryReportDto> allResults = new ArrayList<>();
            List<DateInterval> intervals = calculateIntervals(reportDto.getStartDate(), reportDto.getEndDate(), entity.getInterval());

            for (DateInterval interval : intervals) {
                List<Object[]> rawResults = oneTimeReportRepository.getCountryReportData(
                        reportDto.getScopes(),
                        interval.getStart(),
                        interval.getEnd()
                );

                List<CountryReportDto> results = mapCountryResultsToDtos(rawResults);
                
                try {
                    java.time.LocalDate intervalDate = java.time.LocalDate.parse(interval.getStart());
                    for (CountryReportDto dto : results) {
                        dto.setDate(intervalDate);
                    }
                } catch (Exception ex) {
                    // ignore
                }

                allResults.addAll(results);
            }

            log.info("Country report query executed successfully. Returned {} rows", allResults.size());

            String csvFilePath = com.adz.adzimpression.util.CsvConverter.saveCountryReportCsv(allResults, entity, REPORTS_FOLDER);
            entity.setCsvFilePath(csvFilePath);
            entity.setStatus("GENERATED");
            oneTimeReportRepository.save(entity);
            log.info("CSV country report saved to: {}", csvFilePath);

        } catch (Exception e) {
            log.error("Error executing country report query", e);
            entity.setStatus("FAILED");
            oneTimeReportRepository.save(entity);
        }
    }

    private List<CountryReportDto> mapCountryResultsToDtos(List<Object[]> rawResults) {
        List<CountryReportDto> dtos = new ArrayList<>();
        for (Object[] row : rawResults) {
            CountryReportDto dto = new CountryReportDto();
            dto.setCampaignId(toLongSafe(getSafely(row, 0)));
            dto.setCampaignName(getSafely(row, 1) != null ? getSafely(row, 1).toString() : null);
            dto.setCountry(getSafely(row, 2) != null ? getSafely(row, 2).toString() : null);
            dto.setRequest(toDoubleSafe(getSafely(row, 3)));
            dto.setResponse(toDoubleSafe(getSafely(row, 4)));
            dto.setTotalWin(toDoubleSafe(getSafely(row, 5)));
            dto.setClicks(toDoubleSafe(getSafely(row, 6)));
            dtos.add(dto);
        }
        return dtos;
    }

    private void executeCityReportQuery(ApiRequestReport reportDto, OneTimeReport entity) {
        try {
            if (reportDto.getScopes() == null || reportDto.getScopes().isEmpty()) {
                log.warn("No scopes/campaign IDs provided in city report request");
                entity.setStatus("FAILED");
                oneTimeReportRepository.save(entity);
                return;
            }
            if (reportDto.getStartDate() == null || reportDto.getEndDate() == null) {
                log.warn("Start date or end date is missing in city report request");
                entity.setStatus("FAILED");
                oneTimeReportRepository.save(entity);
                return;
            }

            List<CityReportDto> allResults = new ArrayList<>();
            List<DateInterval> intervals = calculateIntervals(reportDto.getStartDate(), reportDto.getEndDate(), entity.getInterval());

            for (DateInterval interval : intervals) {
                List<Object[]> rawResults = oneTimeReportRepository.getCityReportData(
                        reportDto.getScopes(),
                        interval.getStart(),
                        interval.getEnd()
                );

                List<CityReportDto> results = mapCityResultsToDtos(rawResults);
                
                try {
                    java.time.LocalDate intervalDate = java.time.LocalDate.parse(interval.getStart());
                    for (CityReportDto dto : results) {
                        dto.setDate(intervalDate);
                    }
                } catch (Exception ex) {
                    // ignore
                }

                allResults.addAll(results);
            }

            log.info("City report query executed successfully. Returned {} rows", allResults.size());

            String csvFilePath = com.adz.adzimpression.util.CsvConverter.saveCityReportCsv(allResults, entity, REPORTS_FOLDER);
            entity.setCsvFilePath(csvFilePath);
            entity.setStatus("GENERATED");
            oneTimeReportRepository.save(entity);
            log.info("CSV city report saved to: {}", csvFilePath);

        } catch (Exception e) {
            log.error("Error executing city report query", e);
            entity.setStatus("FAILED");
            oneTimeReportRepository.save(entity);
        }
    }

    private List<CityReportDto> mapCityResultsToDtos(List<Object[]> rawResults) {
        List<CityReportDto> dtos = new ArrayList<>();
        for (Object[] row : rawResults) {
            CityReportDto dto = new CityReportDto();
            dto.setCampaignId(toLongSafe(getSafely(row, 0)));
            dto.setCampaignName(getSafely(row, 1) != null ? getSafely(row, 1).toString() : null);
            dto.setCountry(getSafely(row, 2) != null ? getSafely(row, 2).toString() : null);
            dto.setCity(getSafely(row, 3) != null ? getSafely(row, 3).toString() : null);
            dto.setRequest(toDoubleSafe(getSafely(row, 4)));
            dto.setResponse(toDoubleSafe(getSafely(row, 5)));
            dto.setTotalWin(toDoubleSafe(getSafely(row, 6)));
            dto.setClicks(toDoubleSafe(getSafely(row, 7)));
            dtos.add(dto);
        }
        return dtos;
    }

    private void executeDeviceTypeReportQuery(ApiRequestReport reportDto, OneTimeReport entity) {
        try {
            if (reportDto.getScopes() == null || reportDto.getScopes().isEmpty()) {
                log.warn("No scopes/campaign IDs provided in device type report request");
                entity.setStatus("FAILED");
                oneTimeReportRepository.save(entity);
                return;
            }
            if (reportDto.getStartDate() == null || reportDto.getEndDate() == null) {
                log.warn("Start date or end date is missing in device type report request");
                entity.setStatus("FAILED");
                oneTimeReportRepository.save(entity);
                return;
            }

            List<DeviceTypeReportDto> allResults = new ArrayList<>();
            List<DateInterval> intervals = calculateIntervals(reportDto.getStartDate(), reportDto.getEndDate(), entity.getInterval());

            for (DateInterval interval : intervals) {
                List<Object[]> rawResults = oneTimeReportRepository.getDeviceTypeReportData(
                        reportDto.getScopes(),
                        interval.getStart(),
                        interval.getEnd()
                );

                List<DeviceTypeReportDto> results = mapDeviceTypeResultsToDtos(rawResults);
                
                try {
                    java.time.LocalDate intervalDate = java.time.LocalDate.parse(interval.getStart());
                    for (DeviceTypeReportDto dto : results) {
                        dto.setDate(intervalDate);
                    }
                } catch (Exception ex) {
                    // ignore
                }

                allResults.addAll(results);
            }

            log.info("Device type report query executed successfully. Returned {} rows", allResults.size());

            String csvFilePath = com.adz.adzimpression.util.CsvConverter.saveDeviceTypeReportCsv(allResults, entity, REPORTS_FOLDER);
            entity.setCsvFilePath(csvFilePath);
            entity.setStatus("GENERATED");
            oneTimeReportRepository.save(entity);
            log.info("CSV device type report saved to: {}", csvFilePath);

        } catch (Exception e) {
            log.error("Error executing device type report query", e);
            entity.setStatus("FAILED");
            oneTimeReportRepository.save(entity);
        }
    }

    private List<DeviceTypeReportDto> mapDeviceTypeResultsToDtos(List<Object[]> rawResults) {
        List<DeviceTypeReportDto> dtos = new ArrayList<>();
        for (Object[] row : rawResults) {
            DeviceTypeReportDto dto = new DeviceTypeReportDto();
            dto.setCampaignId(toLongSafe(getSafely(row, 0)));
            dto.setCampaignName(getSafely(row, 1) != null ? getSafely(row, 1).toString() : null);
            dto.setKibanaDeviceTypeId(toIntegerSafe(getSafely(row, 2)));
            dto.setDeviceTypeName(getSafely(row, 3) != null ? getSafely(row, 3).toString() : null);
            dto.setImpressions(toDoubleSafe(getSafely(row, 4)));
            dto.setRequests(toDoubleSafe(getSafely(row, 5)));
            dto.setResponses(toDoubleSafe(getSafely(row, 6)));
            dto.setWins(toDoubleSafe(getSafely(row, 7)));
            dtos.add(dto);
        }
        return dtos;
    }

}