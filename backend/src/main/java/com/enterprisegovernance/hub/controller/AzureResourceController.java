package com.enterprisegovernance.hub.controller;

import com.enterprisegovernance.hub.domain.AzureResource;
import com.enterprisegovernance.hub.service.AzureResourceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/azure-resources")
public class AzureResourceController {

    private final AzureResourceService azureResourceService;

    public AzureResourceController(AzureResourceService azureResourceService) {
        this.azureResourceService = azureResourceService;
    }

    @GetMapping
    public ResponseEntity<List<AzureResource>> getAllAzureResources() {
        return ResponseEntity.ok(azureResourceService.getAllAzureResources());
    }
}