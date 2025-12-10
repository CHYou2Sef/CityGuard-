# API Gateway Test Script

Write-Host "=== API Gateway Test Suite ===" -ForegroundColor Cyan
Write-Host "Gateway: http://localhost:8888`n"

$endpoints = @(
    @("Service A (SOAP)", "http://localhost:8888/soap/ws/zoning.wsdl"),
    @("Service B (REST)", "http://localhost:8888/rest/api/incidents"),
    @("Service C (GraphQL)", "http://localhost:8888/graphql/graphiql")
)

foreach ($ep in $endpoints) {
    $name = $ep[0]
    $url = $ep[1]
    
    Write-Host "Testing $name..." -NoNewline
    try {
        $response = Invoke-WebRequest -Uri $url -Method GET -UseBasicParsing -ErrorAction Stop
        if ($response.StatusCode -eq 200) {
            Write-Host " SUCCESS (200 OK)" -ForegroundColor Green
        }
        else {
            Write-Host " FAILED ($($response.StatusCode))" -ForegroundColor Red
        }
    }
    catch {
        Write-Host " FAILED ($($_.Exception.Message))" -ForegroundColor Red
    }
}
