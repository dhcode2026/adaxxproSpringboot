package com.adz.adzimpression.util;

import com.opencsv.CSVWriter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Slf4j
@Component
public class CsvUtil {

    private static final String REPORT_DIR = "D:/reports";
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");

    public static String writeCsv(List<String[]> data, String fileName) throws IOException {

        String dateFolder = LocalDate.now().format(dateFormatter);
        String dirPath = REPORT_DIR + "/" + dateFolder;
        File directory = new File(dirPath);

        if (!directory.exists()) {
            boolean created = directory.mkdirs();
            if (!created) {
                log.error("Failed to create directory: {}", dirPath);
                throw new IOException("Unable to create report directory");
            }
        }

        // Generate file path
        String filePath = dirPath + "/" + fileName;

        try (FileWriter fw = new FileWriter(filePath);
             CSVWriter writer = new CSVWriter(fw)) {

            writer.writeAll(data, false);
            writer.flush();

            log.info("CSV file created successfully: {}", filePath);
            return filePath;

        } catch (IOException e) {
            log.error("Error writing CSV file: {}", e.getMessage());
            throw new IOException("Failed to generate CSV file", e);
        }
    }

    public static String generateFileName(Long reportId) {
        return "report_" + reportId + ".csv";
    }
}

