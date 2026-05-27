package com.enterprisegovernance.hub.service;

import com.enterprisegovernance.hub.domain.SystemInventory;
import com.enterprisegovernance.hub.repository.SystemInventoryRepository;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Date;
import java.util.List;

@Service
public class SystemInventoryService {

    private final SystemInventoryRepository systemInventoryRepository;

    public SystemInventoryService(SystemInventoryRepository systemInventoryRepository) {
        this.systemInventoryRepository = systemInventoryRepository;
    }

    public List<SystemInventory> getAllInventory() {
        return systemInventoryRepository.findAll();
    }

    public SystemInventory runAudit() {
        SystemInventory inventory = new SystemInventory();
        inventory.setInstalledSoftware(executePowerShellCommand("Get-ItemProperty HKLM:\\Software\\Wow6432Node\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\* | Select-Object DisplayName, DisplayVersion, Publisher, InstallDate | Format-Table -AutoSize"));
        inventory.setRunningServices(executePowerShellCommand("Get-Service"));
        inventory.setCpuUsage(executePowerShellCommand("Get-CimInstance Win32_Processor | Measure-Object -Property LoadPercentage -Average | Select-Object Average"));
        inventory.setRamUsage(executePowerShellCommand("Get-CimInstance Win32_OperatingSystem | Select-Object @{Name='Total';Expression={$_.TotalVisibleMemorySize / 1MB}}, @{Name='Free';Expression={$_.FreePhysicalMemory / 1MB}}"));
        inventory.setLocalUsers(executePowerShellCommand("Get-LocalUser"));
        inventory.setLocalGroups(executePowerShellCommand("Get-LocalGroup"));
        inventory.setEventLogs(executePowerShellCommand("Get-WinEvent -LogName Application -MaxEvents 10"));
        inventory.setScanDate(new Date());

        return systemInventoryRepository.save(inventory);
    }

    private String executePowerShellCommand(String command) {
        StringBuilder output = new StringBuilder();
        try {
            ProcessBuilder processBuilder = new ProcessBuilder("powershell.exe", "-Command", command);
            Process process = processBuilder.start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }
            process.waitFor();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return "Error executing command: " + command;
        }
        return output.toString();
    }
}