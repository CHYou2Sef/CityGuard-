# Service B REST API Test Script
# > powershell -ExecutionPolicy Bypass -File .\test-service-b.ps1

#<=== Service B Test Suite ===
#Test 1: List Incidents
#SUCCESS: Listed incidents

#Test 2: Create Incident
#SUCCESS: Created incident ID 8

#Test 3: Get Incident
#SUCCESS: Retrieved incident
#



Write-Host "=== Service B Test Suite ==="

$baseUrl = "http://localhost:8082/api/incidents"

# Test 1: List Incidents
Write-Host "Test 1: List Incidents"
try {
    $response = Invoke-WebRequest -Uri $baseUrl -Method GET -UseBasicParsing
    Write-Host "SUCCESS: Listed incidents" -ForegroundColor Green
}
catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

# Test 2: Create Incident
Write-Host "`nTest 2: Create Incident"
$body = @{
    type          = "POTHOLE"
    description   = "Test Incident"
    latitude      = 36.0
    longitude     = 10.0
    address       = "Test St"
    governorate   = "TUNIS"
    city          = "Tunis"
    reporterName  = "Tester"
    reporterPhone = "+216 20 123 456"
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri $baseUrl -Method POST -Body $body -ContentType "application/json" -UseBasicParsing
    $json = $response.Content | ConvertFrom-Json
    $id = $json.id
    Write-Host "SUCCESS: Created incident ID $id" -ForegroundColor Green

    # Test 3: Get Incident
    Write-Host "`nTest 3: Get Incident"
    $response = Invoke-WebRequest -Uri "$baseUrl/$id" -Method GET -UseBasicParsing
    Write-Host "SUCCESS: Retrieved incident" -ForegroundColor Green

}
catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
}
