package com.adz.adzimpression.service.kibanastatus;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.concurrent.*;

@Service
public class KibanaApiMonitorService {

    private final KibanaMonitorApiService apiService;
    private final KibanaEmailService emailService;

    @Value("${kibana.monitor.retry.count}")
    private int retryCount;

    @Value("${kibana.monitor.retry.delay}")
    private long retryDelay;

    private boolean alertSent = false;

    private final ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(1);

    public KibanaApiMonitorService(KibanaMonitorApiService apiService,
                                   KibanaEmailService emailService) {
        this.apiService = apiService;
        this.emailService = emailService;
    }

    @Scheduled(fixedRateString = "${kibana.monitor.interval}")
    public void monitorApi() {

        CompletableFuture<Boolean> future = new CompletableFuture<>();

        checkWithRetryAsync(1, future);

        future.thenAccept(success -> {
            if (!success && !alertSent) {
                emailService.sendServerDownAlert();
                alertSent = true;
            }

            if (success) {
                alertSent = false;
            }
        });
    }

    private void checkWithRetryAsync(int attempt, CompletableFuture<Boolean> future) {

        boolean isAlive = apiService.isApiAlive();

        if (isAlive) {
            System.out.println("API is UP ");
            future.complete(true);
            return;
        }

        System.out.println("Attempt " + attempt + " failed ");

        if (attempt >= retryCount) {
            future.complete(false);
            return;
        }

        scheduler.schedule(() ->
                        checkWithRetryAsync(attempt + 1, future),
                retryDelay,
                TimeUnit.MILLISECONDS
        );
    }
}