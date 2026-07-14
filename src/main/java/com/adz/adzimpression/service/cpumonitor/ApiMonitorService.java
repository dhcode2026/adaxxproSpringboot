package com.adz.adzimpression.service.cpumonitor;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class ApiMonitorService {

    private final SystemMonitorApiService apiService;
    private final EmailService emailService;
    private final CpuReaderService cpuReaderService;

    private boolean apiAlertSent = false;
    private boolean cpuCriticalAlertSent = false;

    public ApiMonitorService(SystemMonitorApiService apiService,
                             EmailService emailService,
                             CpuReaderService cpuReaderService) {
        this.apiService = apiService;
        this.emailService = emailService;
        this.cpuReaderService = cpuReaderService;
    }

    @Scheduled(fixedRateString = "${monitor.interval}")
    public void monitorSystem() {

   
        boolean isAlive = apiService.isApiAlive();

        if (!isAlive && !apiAlertSent) {
            emailService.sendServerDownAlert();
            apiAlertSent = true;
        }

        if (isAlive) {
            apiAlertSent = false;
        }

       
        double cpu = cpuReaderService.getCpu();

        System.out.println("CPU: " + cpu);


        if (cpu >= 90 && !cpuCriticalAlertSent) {
            emailService.sendCpuCriticalAlert(cpu);
            cpuCriticalAlertSent = true;
        }

        if (cpu < 90) {
            cpuCriticalAlertSent = false;
        }
    }
}