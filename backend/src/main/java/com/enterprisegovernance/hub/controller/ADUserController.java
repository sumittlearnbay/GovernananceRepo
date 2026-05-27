package com.enterprisegovernance.hub.controller;

import com.enterprisegovernance.hub.domain.ADUser;
import com.enterprisegovernance.hub.service.ADUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ad-users")
public class ADUserController {

    private final ADUserService adUserService;

    public ADUserController(ADUserService adUserService) {
        this.adUserService = adUserService;
    }

    @GetMapping
    public ResponseEntity<List<ADUser>> getAllADUsers() {
        return ResponseEntity.ok(adUserService.getAllADUsers());
    }
}