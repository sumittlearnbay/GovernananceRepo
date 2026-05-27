Get-CimInstance Win32_OperatingSystem | Select-Object @{Name='Total';Expression={$_.TotalVisibleMemorySize / 1MB}}, @{Name='Free';Expression={$_.FreePhysicalMemory / 1MB}}
