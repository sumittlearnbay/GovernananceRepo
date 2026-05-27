package com.enterprisegovernance.hub.service;

import com.enterprisegovernance.hub.domain.Application;
import com.enterprisegovernance.hub.repository.ApplicationRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    @PostConstruct
    public void loadMockData() {
        if (applicationRepository.count() == 0) {
            Application app1 = new Application();
            app1.setApplicationName("CRM");
            app1.setOwner("Sales");
            app1.setEnvironment("Production");
            app1.setHealthStatus("Healthy");
            app1.setAuditStatus("Compliant");
            applicationRepository.save(app1);

            Application app2 = new Application();
            app2.setApplicationName("ERP");
            app2.setOwner("Finance");
            app2.setEnvironment("Production");
            app2.setHealthStatus("Degraded");
            app2.setAuditStatus("Needs Review");
            applicationRepository.save(app2);

            Application app3 = new Application();
            app3.setApplicationName("HR Portal");
            app3.setOwner("HR");
            app3.setEnvironment("Development");
            app3.setHealthStatus("Healthy");
            app3.setAuditStatus("Compliant");
            applicationRepository.save(app3);
        }
    }
}