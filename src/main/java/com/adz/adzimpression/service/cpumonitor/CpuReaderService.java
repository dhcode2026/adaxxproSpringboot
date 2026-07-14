package com.adz.adzimpression.service.cpumonitor;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CpuReaderService {

    private final SystemMonitorApiService apiService;
    private final ObjectMapper mapper = new ObjectMapper();

    public CpuReaderService(SystemMonitorApiService apiService) {
        this.apiService = apiService;
    }

    public double getCpu() {

        try {

            String response = apiService.fetchSystemStatus();



            if (response == null || response.isEmpty()) {
                return 0;
            }

            Map<String, Object> json =
                    mapper.readValue(response, new TypeReference<Map<String, Object>>() {});

            String sparkJson = null;

         
            if (json.containsKey("cpu")) {
                return Double.parseDouble(json.get("cpu").toString());
            }

          
            if (json.containsKey("sparklines")) {
                sparkJson = json.get("sparklines").toString();
            }

          
            else if (json.get("data") instanceof Map) {
                Map<String, Object> data = (Map<String, Object>) json.get("data");
                Object spark = data.get("sparklines");
                if (spark != null) {
                    sparkJson = spark.toString();
                }
            }

            if (sparkJson == null) {
                System.out.println("No CPU source found");
                return 0;
            }

            Map<String, Object> spark =
                    mapper.readValue(sparkJson, new TypeReference<Map<String, Object>>() {});

            Object cpuObj = spark.get("cpu");

            if (cpuObj == null) {
                return 0;
            }

            return Double.parseDouble(cpuObj.toString());

        } catch (Exception e) {
            System.out.println("CPU parsing error: " + e.getMessage());
            return 0;
        }
    }
}