package com.enterprisegovernance.hub.scheduler;

import com.enterprisegovernance.hub.service.SystemInventoryService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AuditScheduler {

    private final SystemInventoryService systemInventoryService;

    public AuditScheduler(SystemInventoryService systemInventoryService) {
        this.systemInventoryService = systemInventoryService;
    }

    @Scheduled(cron = "0 0 0 * * ?") // Run every day at midnight
    public void scheduleAudit() {
        systemInventoryService.runAudit();
    }
}