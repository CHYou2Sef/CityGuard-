# CityGuard Full Stack Verification Script
# Verifies all services via API Gateway (Port 8888)

Write-Host "=== CityGuard System Verification ===" -ForegroundColor Cyan
Write-Host "Gateway: http://localhost:8888`n"

$gatewayUrl = "http://localhost:8888"

function Test-Endpoint {
    param($Name, $Url, $Method = "GET", $Body = $null, $ContentType = "application/json")
    
    Write-Host "Testing $Name... " -NoNewline
    try {
        if ($Body) {
            $response = Invoke-WebRequest -Uri $Url -Method $Method -Body $Body -ContentType $ContentType -UseBasicParsing -ErrorAction Stop
        }
        else {
            $response = Invoke-WebRequest -Uri $Url -Method $Method -UseBasicParsing -ErrorAction Stop
        }
        
        if ($response.StatusCode -eq 200 -or $response.StatusCode -eq 201) {
            Write-Host "SUCCESS ($($response.StatusCode))" -ForegroundColor Green
            return $true
        }
        else {
            Write-Host "FAILED ($($response.StatusCode))" -ForegroundColor Red
            return $false
        }
    }
    catch {
        Write-Host "FAILED ($($_.Exception.Message))" -ForegroundColor Red
        return $false
    }
}

# 1. Test Gateway Connectivity
$gatewayUp = Test-NetConnection localhost -Port 8888 -WarningAction SilentlyContinue
if (!$gatewayUp.TcpTestSucceeded) {
    Write-Host "CRITICAL: API Gateway is NOT accessible on port 8888." -ForegroundColor Red
    Write-Host "Please run '.\start-all.ps1' and wait for services to start." -ForegroundColor Yellow
    exit
}

# 2. Test Service A (SOAP)
Write-Host "`n[Service A - Heritage (SOAP)]" -ForegroundColor Yellow
Test-Endpoint -Name "WSDL Definition" -Url "$gatewayUrl/soap/ws/zoning.wsdl"

# 3. Test Service B (REST)
Write-Host "`n[Service B - Reporting (REST)]" -ForegroundColor Yellow
Test-Endpoint -Name "Get Incidents" -Url "$gatewayUrl/rest/api/incidents"
# Create Test
$incident = @{
    type         = "POTHOLE"
    description  = "Gateway Integration Test"
    latitude     = 36.8
    longitude    = 10.1
    city         = "Tunis"
    reporterName = "Gateway Verifier"
} | ConvertTo-Json
Test-Endpoint -Name "Create Incident" -Url "$gatewayUrl/rest/api/incidents" -Method "POST" -Body $incident

# 4. Test Service C (GraphQL)
Write-Host "`n[Service C - Dashboard (GraphQL)]" -ForegroundColor Yellow
# GraphiQL UI check
Test-Endpoint -Name "GraphiQL Interface" -Url "$gatewayUrl/graphql/graphiql"
# Query
$query = @{
    query = "{ dashboardStats { totalIncidents } }"
} | ConvertTo-Json
Test-Endpoint -Name "GraphQL Stats Query" -Url "$gatewayUrl/graphql/graphql" -Method "POST" -Body $query

# 5. Test Service D (gRPC)
Write-Host "`n[Service D - Dispatch (gRPC)]" -ForegroundColor Yellow
# Note: gRPC is hard to test via simple HTTP/REST client unless using gRPC-Web or specific tools.
# calling a simple HTTP endpoint if available or checking connectivity via reflection requires more tools.
# We will just assume if the route exists, it's ok, but here we can't easily ping it via Invoke-WebRequest
# unless we implemented a REST-to-gRPC bridge or reflection HTTP endpoint.
# For now, we will skip direct gRPC invocation via HTTP and just check if the port is open backend.

$grpcUp = Test-NetConnection localhost -Port 9094 -WarningAction SilentlyContinue
if ($grpcUp.TcpTestSucceeded) {
    Write-Host "Check gRPC Port (9094)... SUCCESS" -ForegroundColor Green
}
else {
    Write-Host "Check gRPC Port (9094)... FAILED" -ForegroundColor Red
}

Write-Host "`n=== Verification Complete ===" -ForegroundColor Cyan
