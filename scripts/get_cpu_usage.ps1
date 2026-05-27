Get-CimInstance Win32_Processor | Measure-Object -Property LoadPercentage -Average | Select-Object Average
