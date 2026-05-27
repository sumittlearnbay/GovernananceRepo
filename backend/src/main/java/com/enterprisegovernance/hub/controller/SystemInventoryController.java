package com.enterprisegovernance.hub.controller;

import com.enterprisegovernance.hub.domain.SystemInventory;
import com.enterprisegovernance.hub.service.SystemInventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/system-inventory")
public class SystemInventoryController {

    private final SystemInventoryService systemInventoryService;

    public SystemInventoryController(SystemInventoryService systemInventoryService) {
        this.systemInventoryService = systemInventoryService;
    }

    @GetMapping
    public ResponseEntity<List<SystemInventory>> getAllInventory() {
        return ResponseEntity.ok(systemInventoryService.getAllInventory());
    }

    @PostMapping("/run-audit")
    public ResponseEntity<SystemInventory> runAudit() {
        return ResponseEntity.ok(systemInventoryService.runAudit());
    }
}