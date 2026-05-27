package com.enterprisegovernance.hub.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name = "system_inventory")
@Data
public class SystemInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String installedSoftware;
    private String runningServices;
    private String cpuUsage;
    private String ramUsage;
    private String localUsers;
    private String localGroups;
    private String eventLogs;
    private Date scanDate;
}