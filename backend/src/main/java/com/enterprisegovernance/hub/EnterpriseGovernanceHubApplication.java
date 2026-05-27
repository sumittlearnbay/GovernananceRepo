package com.enterprisegovernance.hub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EnterpriseGovernanceHubApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnterpriseGovernanceHubApplication.class, args);
    }

}