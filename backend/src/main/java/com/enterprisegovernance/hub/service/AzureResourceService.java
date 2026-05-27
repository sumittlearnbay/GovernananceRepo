package com.enterprisegovernance.hub.service;

import com.enterprisegovernance.hub.domain.AzureResource;
import com.enterprisegovernance.hub.repository.AzureResourceRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AzureResourceService {

    private final AzureResourceRepository azureResourceRepository;

    public AzureResourceService(AzureResourceRepository azureResourceRepository) {
        this.azureResourceRepository = azureResourceRepository;
    }

    public List<AzureResource> getAllAzureResources() {
        return azureResourceRepository.findAll();
    }

    @PostConstruct
    public void loadMockData() {
        if (azureResourceRepository.count() == 0) {
            AzureResource vm = new AzureResource();
            vm.setResourceName("prod-vm-01");
            vm.setResourceType("Virtual Machine");
            vm.setResourceGroup("prod-rg");
            vm.setSubscription("prod-sub");
            vm.setCost(150.00);
            azureResourceRepository.save(vm);

            AzureResource storage = new AzureResource();
            storage.setResourceName("prod-storage-account");
            storage.setResourceType("Storage Account");
            storage.setResourceGroup("prod-rg");
            storage.setSubscription("prod-sub");
            storage.setCost(50.00);
            azureResourceRepository.save(storage);

            AzureResource db = new AzureResource();
            db.setResourceName("dev-db-01");
            db.setResourceType("SQL Database");
            db.setResourceGroup("dev-rg");
            db.setSubscription("dev-sub");
            db.setCost(250.00);
            azureResourceRepository.save(db);
        }
    }
}