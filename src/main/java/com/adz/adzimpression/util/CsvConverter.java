package com.adz.adzimpression.util;

import com.adz.adzimpression.payload.onetimereport.CampaignReportDto;
import com.adz.adzimpression.payload.onetimereport.CreativeReportDto;
import com.adz.adzimpression.payload.onetimereport.AdsSizeReportDto;
import com.adz.adzimpression.payload.onetimereport.CountryReportDto;
import com.adz.adzimpression.payload.onetimereport.CityReportDto;
import com.adz.adzimpression.payload.onetimereport.DeviceTypeReportDto;
import com.adz.adzimpression.model.OneTimeReport;
import com.opencsv.CSVWriter;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;


public class CsvConverter {

    private static String createCsv(String[] header, List<String[]> rows, OneTimeReport entity, String reportsFolder) throws IOException {
        if (reportsFolder == null || reportsFolder.isBlank()) {
            reportsFolder = "reports";
        }

        Path reportsDir = Paths.get(reportsFolder);
        if (!Files.exists(reportsDir)) {
            Files.createDirectories(reportsDir);
        }

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String reportName = entity.getReportName() != null ? entity.getReportName().replaceAll("[^a-zA-Z0-9_-]", "_") : "report";
        String filename = String.format("%s_%s_%d.csv", reportName, timestamp, System.currentTimeMillis());
        String filepath = reportsDir.resolve(filename).toString();

        try (FileWriter fileWriter = new FileWriter(filepath);
             CSVWriter csvWriter = new CSVWriter(fileWriter)) {

            csvWriter.writeNext(header);
            for (String[] row : rows) {
                csvWriter.writeNext(row);
            }
            csvWriter.flush();
        }

        return filepath;
    }

    public static String saveCampaignReportCsv(List<CampaignReportDto> results, OneTimeReport entity, String reportsFolder) throws IOException {
        String[] header = {
                "Date", "Name", "Status", "Total Budget", "Price", "Campaign Type",
                "Target CPC", "Actual Price", "Total Clicks", "Total Response",
                "Impressions Won", "Win Rate", "Campaign ID", "Total Spend",
                "Activate Time", "Expire Time", "Created User ID"
        };

        List<String[]> rows = new java.util.ArrayList<>();
        for (CampaignReportDto result : results) {
            String[] row = {
                    result.getDate() != null ? result.getDate().toString() : "",
                    result.getName() != null ? result.getName() : "",
                    result.getStatus() != null ? result.getStatus() : "",
                    result.getTotalBudget() != null ? result.getTotalBudget().toString() : "",
                    result.getPrice() != null ? result.getPrice().toString() : "",
                    result.getCampaignType() != null ? result.getCampaignType() : "",
                    result.getTargetCpc() != null ? result.getTargetCpc().toString() : "",
                    result.getActualPrice() != null ? result.getActualPrice().toString() : "",
                    result.getTotalClicks() != null ? result.getTotalClicks().toString() : "",
                    result.getTotalResponse() != null ? result.getTotalResponse().toString() : "",
                    result.getImpressionsWon() != null ? result.getImpressionsWon().toString() : "",
                    result.getWinRate() != null ? result.getWinRate().toString() : "",
                    result.getCampaignId() != null ? result.getCampaignId().toString() : "",
                    result.getTotalSpend() != null ? result.getTotalSpend().toString() : "",
                    result.getActivateTime() != null ? result.getActivateTime().toString() : "",
                    result.getExpireTime() != null ? result.getExpireTime().toString() : "",
                    result.getCreatedUserId() != null ? result.getCreatedUserId().toString() : ""
            };
            rows.add(row);
        }

        return createCsv(header, rows, entity, reportsFolder);
    }

    public static String saveCreativeReportCsv(List<CreativeReportDto> results, OneTimeReport entity, String reportsFolder) throws IOException {
        String[] header = {
                "Date", "Campaign ID", "Creatives ID", "Name", "Creative Type", "Kibana Total Win",
                "Start Count Sum", "Percent 25 Sum", "Percent 50 Sum", "Percent 75 Sum",
                "Complete Count Sum", "Media Spend", "Conversion", "Formula Total Win",
                "Total Clicks", "Impressions Won"
        };

        List<String[]> rows = new java.util.ArrayList<>();
        for (CreativeReportDto result : results) {
            String[] row = {
                    result.getDate() != null ? result.getDate().toString() : "",
                    result.getCampaignId() != null ? result.getCampaignId().toString() : "",
                    result.getCreativesId() != null ? result.getCreativesId().toString() : "",
                    result.getName() != null ? result.getName() : "",
                    result.getCreativeType() != null ? result.getCreativeType() : "",
                    result.getKibanaTotalWin() != null ? result.getKibanaTotalWin().toString() : "",
                    result.getStartCountSum() != null ? result.getStartCountSum().toString() : "",
                    result.getPercent25Sum() != null ? result.getPercent25Sum().toString() : "",
                    result.getPercent50Sum() != null ? result.getPercent50Sum().toString() : "",
                    result.getPercent75Sum() != null ? result.getPercent75Sum().toString() : "",
                    result.getCompleteCountSum() != null ? result.getCompleteCountSum().toString() : "",
                    result.getMediaSpend() != null ? result.getMediaSpend().toString() : "",
                    result.getConversion() != null ? result.getConversion().toString() : "",
                    result.getFormulaTotalWin() != null ? result.getFormulaTotalWin().toString() : "",
                    result.getTotalClicks() != null ? result.getTotalClicks().toString() : "",
                    result.getImpressionsWon() != null ? result.getImpressionsWon().toString() : ""
            };
            rows.add(row);
        }

        return createCsv(header, rows, entity, reportsFolder);
    }

    public static String saveAdsSizeReportCsv(List<AdsSizeReportDto> results, OneTimeReport entity, String reportsFolder) throws IOException {
        String[] header = {
                "Date", "Campaign ID", "Creatives ID", "Name", "Creative Type", "Banner Height", "Banner Width",
                "Vast Video Height", "Vast Video Width", "Kibana Total Win",
                "Start Count Sum", "Percent 25 Sum", "Percent 50 Sum", "Percent 75 Sum",
                "Complete Count Sum", "Media Spend", "Conversion", "Formula Total Win",
                "Total Clicks", "Impressions Won"
        };

        List<String[]> rows = new java.util.ArrayList<>();
        for (AdsSizeReportDto result : results) {
            String[] row = {
                    result.getDate() != null ? result.getDate().toString() : "",
                    result.getCampaignId() != null ? result.getCampaignId().toString() : "",
                    result.getCreativesId() != null ? result.getCreativesId().toString() : "",
                    result.getName() != null ? result.getName() : "",
                    result.getCreativeType() != null ? result.getCreativeType() : "",
                    result.getBannerHeight() != null ? result.getBannerHeight().toString() : "",
                    result.getBannerWidth() != null ? result.getBannerWidth().toString() : "",
                    result.getVastVideoHeight() != null ? result.getVastVideoHeight().toString() : "",
                    result.getVastVideoWidth() != null ? result.getVastVideoWidth().toString() : "",
                    result.getKibanaTotalWin() != null ? result.getKibanaTotalWin().toString() : "",
                    result.getStartCountSum() != null ? result.getStartCountSum().toString() : "",
                    result.getPercent25Sum() != null ? result.getPercent25Sum().toString() : "",
                    result.getPercent50Sum() != null ? result.getPercent50Sum().toString() : "",
                    result.getPercent75Sum() != null ? result.getPercent75Sum().toString() : "",
                    result.getCompleteCountSum() != null ? result.getCompleteCountSum().toString() : "",
                    result.getMediaSpend() != null ? result.getMediaSpend().toString() : "",
                    result.getConversion() != null ? result.getConversion().toString() : "",
                    result.getFormulaTotalWin() != null ? result.getFormulaTotalWin().toString() : "",
                    result.getTotalClicks() != null ? result.getTotalClicks().toString() : "",
                    result.getImpressionsWon() != null ? result.getImpressionsWon().toString() : ""
            };
            rows.add(row);
        }

        return createCsv(header, rows, entity, reportsFolder);
    }

    public static String saveCountryReportCsv(List<CountryReportDto> results, OneTimeReport entity, String reportsFolder) throws IOException {
        String[] header = {
                "Date", "Campaign ID", "Campaign Name", "Country", "Request", "Response", "Total Win", "Clicks"
        };

        List<String[]> rows = new java.util.ArrayList<>();
        for (CountryReportDto result : results) {
            String[] row = {
                    result.getDate() != null ? result.getDate().toString() : "",
                    result.getCampaignId() != null ? result.getCampaignId().toString() : "",
                    result.getCampaignName() != null ? result.getCampaignName() : "",
                    result.getCountry() != null ? result.getCountry() : "",
                    result.getRequest() != null ? result.getRequest().toString() : "",
                    result.getResponse() != null ? result.getResponse().toString() : "",
                    result.getTotalWin() != null ? result.getTotalWin().toString() : "",
                    result.getClicks() != null ? result.getClicks().toString() : ""
            };
            rows.add(row);
        }

        return createCsv(header, rows, entity, reportsFolder);
    }

    public static String saveCityReportCsv(List<CityReportDto> results, OneTimeReport entity, String reportsFolder) throws IOException {
        String[] header = {
                "Date", "Campaign ID", "Campaign Name", "Country", "City", "Request", "Response", "Total Win", "Clicks"
        };

        List<String[]> rows = new java.util.ArrayList<>();
        for (CityReportDto result : results) {
            String[] row = {
                    result.getDate() != null ? result.getDate().toString() : "",
                    result.getCampaignId() != null ? result.getCampaignId().toString() : "",
                    result.getCampaignName() != null ? result.getCampaignName() : "",
                    result.getCountry() != null ? result.getCountry() : "",
                    result.getCity() != null ? result.getCity() : "",
                    result.getRequest() != null ? result.getRequest().toString() : "",
                    result.getResponse() != null ? result.getResponse().toString() : "",
                    result.getTotalWin() != null ? result.getTotalWin().toString() : "",
                    result.getClicks() != null ? result.getClicks().toString() : ""
            };
            rows.add(row);
        }

        return createCsv(header, rows, entity, reportsFolder);
    }

    public static String saveDeviceTypeReportCsv(List<DeviceTypeReportDto> results, OneTimeReport entity, String reportsFolder) throws IOException {
        String[] header = {
                "Date", "Campaign ID", "Campaign Name", "Device Type ID", "Device Type Name", "Impressions", "Requests", "Responses", "Wins"
        };

        List<String[]> rows = new java.util.ArrayList<>();
        for (DeviceTypeReportDto result : results) {
            String[] row = {
                    result.getDate() != null ? result.getDate().toString() : "",
                    result.getCampaignId() != null ? result.getCampaignId().toString() : "",
                    result.getCampaignName() != null ? result.getCampaignName() : "",
                    result.getKibanaDeviceTypeId() != null ? result.getKibanaDeviceTypeId().toString() : "",
                    result.getDeviceTypeName() != null ? result.getDeviceTypeName() : "",
                    result.getImpressions() != null ? result.getImpressions().toString() : "",
                    result.getRequests() != null ? result.getRequests().toString() : "",
                    result.getResponses() != null ? result.getResponses().toString() : "",
                    result.getWins() != null ? result.getWins().toString() : ""
            };
            rows.add(row);
        }

        return createCsv(header, rows, entity, reportsFolder);
    }
}
