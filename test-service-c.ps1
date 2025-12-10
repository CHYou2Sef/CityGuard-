# Service C GraphQL API Test Script
# Run with: .\test-service-c.ps1

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "  Service C GraphQL API Test Suite" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan

$graphqlUrl = "http://localhost:8083/graphql"

# Test 1: Get Dashboard Statistics
Write-Host "[TEST 1] Getting dashboard statistics..." -ForegroundColor Yellow
$query1 = @{
    query = @"
query {
  dashboardStats {
    totalIncidents
    urgentIncidents
    incidentsByStatus {
      status
      count
    }
  }
}
"@
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri $graphqlUrl -Method POST -Body $query1 -ContentType "application/json"
    $data = $response.Content | ConvertFrom-Json
    
    if ($data.data.dashboardStats) {
        Write-Host "✓ SUCCESS: Dashboard stats retrieved" -ForegroundColor Green
        Write-Host "  Total Incidents: $($data.data.dashboardStats.totalIncidents)" -ForegroundColor Gray
        Write-Host "  Urgent Incidents: $($data.data.dashboardStats.urgentIncidents)" -ForegroundColor Gray
    } else {
        Write-Host "✗ FAILED: No data returned" -ForegroundColor Red
    }
} catch {
    Write-Host "✗ FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

# Test 2: Get All Incidents (Limited)
Write-Host "`n[TEST 2] Getting incidents (limit 5)..." -ForegroundColor Yellow
$query2 = @{
    query = @"
query {
  incidents(limit: 5) {
    id
    type
    description
    status
    priority
  }
}
"@
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri $graphqlUrl -Method POST -Body $query2 -ContentType "application/json"
    $data = $response.Content | ConvertFrom-Json
    
    if ($data.data.incidents) {
        $count = $data.data.incidents.Count
        Write-Host "✓ SUCCESS: Retrieved $count incidents" -ForegroundColor Green
        $data.data.incidents | ForEach-Object {
            Write-Host "  - ID: $($_.id), Type: $($_.type), Priority: $($_.priority)" -ForegroundColor Gray
        }
    } else {
        Write-Host "✗ FAILED: No incidents returned" -ForegroundColor Red
    }
} catch {
    Write-Host "✗ FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

# Test 3: Filter by Governorate
Write-Host "`n[TEST 3] Filtering by TUNIS governorate..." -ForegroundColor Yellow
$query3 = @{
    query = @"
query {
  incidentsByGovernorate(governorate: TUNIS) {
    id
    type
    location {
      city
      governorate
    }
  }
}
"@
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri $graphqlUrl -Method POST -Body $query3 -ContentType "application/json"
    $data = $response.Content | ConvertFrom-Json
    
    if ($data.data.incidentsByGovernorate) {
        $count = $data.data.incidentsByGovernorate.Count
        Write-Host "✓ SUCCESS: Found $count incidents in TUNIS" -ForegroundColor Green
    } else {
        Write-Host "✗ FAILED: No incidents found" -ForegroundColor Red
    }
} catch {
    Write-Host "✗ FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

# Test 4: Get Urgent Incidents
Write-Host "`n[TEST 4] Getting urgent incidents..." -ForegroundColor Yellow
$query4 = @{
    query = @"
query {
  urgentIncidents {
    id
    type
    priority
    location {
      city
    }
  }
}
"@
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri $graphqlUrl -Method POST -Body $query4 -ContentType "application/json"
    $data = $response.Content | ConvertFrom-Json
    
    if ($data.data.urgentIncidents) {
        $count = $data.data.urgentIncidents.Count
        Write-Host "✓ SUCCESS: Found $count urgent incidents" -ForegroundColor Green
    } else {
        Write-Host "✓ SUCCESS: No urgent incidents (expected if none exist)" -ForegroundColor Green
    }
} catch {
    Write-Host "✗ FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

# Test 5: Create Incident (Mutation)
Write-Host "`n[TEST 5] Creating new incident..." -ForegroundColor Yellow
$mutation1 = @{
    query = @"
mutation {
  createIncident(input: {
    type: POTHOLE
    description: "Test pothole from PowerShell"
    latitude: 36.8065
    longitude: 10.1815
    city: "Tunis"
    governorate: TUNIS
    reporterPhone: "+216 20 999 888"
  }) {
    id
    type
    status
    priority
  }
}
"@
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri $graphqlUrl -Method POST -Body $mutation1 -ContentType "application/json"
    $data = $response.Content | ConvertFrom-Json
    
    if ($data.data.createIncident) {
        $newId = $data.data.createIncident.id
        Write-Host "✓ SUCCESS: Created incident with ID: $newId" -ForegroundColor Green
        Write-Host "  Type: $($data.data.createIncident.type)" -ForegroundColor Gray
        Write-Host "  Status: $($data.data.createIncident.status)" -ForegroundColor Gray
        Write-Host "  Priority: $($data.data.createIncident.priority)" -ForegroundColor Gray
        
        # Test 6: Update Status
        Write-Host "`n[TEST 6] Updating incident status..." -ForegroundColor Yellow
        $mutation2 = @{
            query = @"
mutation {
  updateIncidentStatus(id: "$newId", status: IN_PROGRESS) {
    id
    status
  }
}
"@
        } | ConvertTo-Json
        
        $response2 = Invoke-WebRequest -Uri $graphqlUrl -Method POST -Body $mutation2 -ContentType "application/json"
        $data2 = $response2.Content | ConvertFrom-Json
        
        if ($data2.data.updateIncidentStatus.status -eq "IN_PROGRESS") {
            Write-Host "✓ SUCCESS: Status updated to IN_PROGRESS" -ForegroundColor Green
        } else {
            Write-Host "✗ FAILED: Status not updated correctly" -ForegroundColor Red
        }
    } else {
        Write-Host "✗ FAILED: Could not create incident" -ForegroundColor Red
    }
} catch {
    Write-Host "✗ FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "  Test Suite Complete!" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan

Write-Host "To test manually with GraphiQL:" -ForegroundColor Yellow
Write-Host "Open browser: http://localhost:8083/graphiql`n" -ForegroundColor Cyan
