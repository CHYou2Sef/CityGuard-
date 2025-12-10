# Start All CityGuard Services
# This script launches all 5 microservices in separate PowerShell windows

$javaPath = "C:\Program Files\Java\jdk-17.0.2"
$baseDir = Get-Location

function Start-ServiceWindow {
    param(
        [string]$Name,
        [string]$Path,
        [string]$Port
    )
    Write-Host "Starting $Name on port $Port..." -ForegroundColor Cyan
    
    $cmd = "
    `$env:JAVA_HOME = '$javaPath';
    Set-Location '$Path';
    Write-Host 'Starting $Name...' -ForegroundColor Green;
    mvn spring-boot:run;
    Read-Host 'Press Enter to close...';
    "
    
    Start-Process powershell -ArgumentList "-NoExit", "-Command", $cmd
}

# 1. Start Database (if not running)
Write-Host "Checking Database..." -ForegroundColor Yellow
if (!(Test-NetConnection localhost -Port 5433 -WarningAction SilentlyContinue).TcpTestSucceeded) {
    Write-Host "Starting PostgreSQL Container..."
    Set-Location "$baseDir\deployment"
    docker-compose up -d
    Start-Sleep -Seconds 5
}
else {
    Write-Host "Database is running." -ForegroundColor Green
}

# 2. Start Service A (SOAP) - 8081
Start-ServiceWindow -Name "Service A (SOAP)" -Path "$baseDir\backend\service-soap-heritage" -Port "8081"

# 3. Start Service B (REST) - 8082
Start-ServiceWindow -Name "Service B (REST)" -Path "$baseDir\backend\service-rest-reporting" -Port "8082"

# 4. Start Service C (GraphQL) - 8083
Start-ServiceWindow -Name "Service C (GraphQL)" -Path "$baseDir\backend\service-graphql-dashboard" -Port "8083"

# 5. Start Service D (gRPC) - 9094
Start-ServiceWindow -Name "Service D (gRPC)" -Path "$baseDir\backend\service-grpc-dispatch" -Port "9094"

# 6. Start API Gateway - 8888
Start-Sleep -Seconds 5 # Wait a bit for others
Start-ServiceWindow -Name "API Gateway" -Path "$baseDir\backend\api-gateway" -Port "8888"

Write-Host "`nAll start commands issued!" -ForegroundColor Green
Write-Host "Verify detailed logs in the opened windows."
Write-Host "Once all services are started, run '.\verify-all.ps1' to test."
