# REST API Testing Alternatives

## Option 1: REST Client (VS Code Extension) ⭐ RECOMMENDED

**Advantages**: Simple, lightweight, file-based, works great in VS Code

### Installation
1. Open VS Code Extensions (Ctrl+Shift+X)
2. Search: "REST Client"
3. Install by Huachao Mao

### Usage
Create a file: `test-api.http` and add:

```http
### Get All Incidents
GET http://localhost:8082/api/incidents

### Get Incident by ID
GET http://localhost:8082/api/incidents/1

### Create Incident - Pothole Tunis
POST http://localhost:8082/api/incidents
Content-Type: application/json

{
  "type": "POTHOLE",
  "description": "Large pothole on Avenue Habib Bourguiba",
  "latitude": 36.8065,
  "longitude": 10.1815,
  "address": "Avenue Habib Bourguiba",
  "governorate": "TUNIS",
  "city": "Tunis",
  "reporterName": "Ahmed Ben Salah",
  "reporterPhone": "+216 20 123 456"
}

### Update Status
PUT http://localhost:8082/api/incidents/1/status
Content-Type: application/json

{
  "status": "IN_PROGRESS"
}

### Filter by Governorate
GET http://localhost:8082/api/incidents?governorate=TUNIS

### Get Statistics
GET http://localhost:8082/api/incidents/stats
```

**How to Run**: Click "Send Request" above each request

---

## Option 2: PowerShell (Built-in, No Installation)

### Using Invoke-WebRequest

**Get All Incidents**
```powershell
Invoke-WebRequest -Uri "http://localhost:8082/api/incidents" -Method GET | Select-Object -ExpandProperty Content | ConvertFrom-Json | ConvertTo-Json -Depth 10
```

**Create Incident**
```powershell
$body = @{
    type = "POTHOLE"
    description = "Test pothole"
    latitude = 36.8065
    longitude = 10.1815
    city = "Tunis"
    reporterPhone = "+216 20 123 456"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:8082/api/incidents" -Method POST -Body $body -ContentType "application/json" | Select-Object -ExpandProperty Content | ConvertFrom-Json | ConvertTo-Json
```

**Get by ID**
```powershell
Invoke-WebRequest -Uri "http://localhost:8082/api/incidents/1" -Method GET | Select-Object -ExpandProperty Content | ConvertFrom-Json | ConvertTo-Json
```

**Update Status**
```powershell
$statusBody = @{
    status = "IN_PROGRESS"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:8082/api/incidents/1/status" -Method PUT -Body $statusBody -ContentType "application/json" | Select-Object -ExpandProperty Content | ConvertFrom-Json | ConvertTo-Json
```

**Get Statistics**
```powershell
Invoke-WebRequest -Uri "http://localhost:8082/api/incidents/stats" -Method GET | Select-Object -ExpandProperty Content | ConvertFrom-Json | ConvertTo-Json
```

---

## Option 3: cURL (Command Line)

**Get All**
```bash
curl http://localhost:8082/api/incidents
```

**Create Incident**
```bash
curl -X POST http://localhost:8082/api/incidents ^
  -H "Content-Type: application/json" ^
  -d "{\"type\":\"POTHOLE\",\"description\":\"Test pothole\",\"latitude\":36.8,\"longitude\":10.2,\"city\":\"Tunis\",\"reporterPhone\":\"+216 20 123 456\"}"
```

**Get by ID**
```bash
curl http://localhost:8082/api/incidents/1
```

**Update Status**
```bash
curl -X PUT http://localhost:8082/api/incidents/1/status ^
  -H "Content-Type: application/json" ^
  -d "{\"status\":\"IN_PROGRESS\"}"
```

**Filter by Governorate**
```bash
curl "http://localhost:8082/api/incidents?governorate=TUNIS"
```

---

## Option 4: Postman Desktop App

### Download & Install
1. Go to: https://www.postman.com/downloads/
2. Download Postman for Windows
3. Install and open

### Quick Start
1. Click "New" → "HTTP Request"
2. Enter URL: `http://localhost:8082/api/incidents`
3. Click "Send"

### Create Request
1. Change method to POST
2. URL: `http://localhost:8082/api/incidents`
3. Go to "Body" tab
4. Select "raw" and "JSON"
5. Paste:
```json
{
  "type": "POTHOLE",
  "description": "Test incident",
  "latitude": 36.8,
  "longitude": 10.2,
  "city": "Tunis",
  "reporterPhone": "+216 20 123 456"
}
```
6. Click "Send"

---

## Option 5: Browser (For GET Requests Only)

Simply open in browser:
- All incidents: `http://localhost:8082/api/incidents`
- By ID: `http://localhost:8082/api/incidents/1`
- Filter: `http://localhost:8082/api/incidents?governorate=TUNIS`
- Stats: `http://localhost:8082/api/incidents/stats`

**Note**: Browser only works for GET requests, not POST/PUT/DELETE

---

## 🎯 Recommended Workflow

### For Quick Tests: REST Client Extension
1. Create `test-api.http` file
2. Add requests
3. Click "Send Request"
4. ✅ Simple, fast, version-controlled

### For Complex Testing: Postman
1. Download Postman
2. Create collection
3. Save requests
4. ✅ Full-featured, team sharing

### For Scripting: PowerShell
1. Use Invoke-WebRequest
2. Automate tests
3. ✅ No installation needed

---

## 🚀 Quick Test Script (PowerShell)

Save as `test-service-b.ps1`:

```powershell
# Test Service B API

Write-Host "Testing Service B REST API..." -ForegroundColor Green

# 1. Get all incidents
Write-Host "`n1. Getting all incidents..." -ForegroundColor Yellow
$response = Invoke-WebRequest -Uri "http://localhost:8082/api/incidents" -Method GET
$incidents = $response.Content | ConvertFrom-Json
Write-Host "Total incidents: $($incidents.totalElements)" -ForegroundColor Cyan

# 2. Get statistics
Write-Host "`n2. Getting statistics..." -ForegroundColor Yellow
$stats = Invoke-WebRequest -Uri "http://localhost:8082/api/incidents/stats" -Method GET | Select-Object -ExpandProperty Content | ConvertFrom-Json
Write-Host "Total: $($stats.total)" -ForegroundColor Cyan

# 3. Create new incident
Write-Host "`n3. Creating new incident..." -ForegroundColor Yellow
$newIncident = @{
    type = "POTHOLE"
    description = "Test pothole from PowerShell"
    latitude = 36.8065
    longitude = 10.1815
    city = "Tunis"
    governorate = "TUNIS"
    reporterPhone = "+216 20 123 456"
} | ConvertTo-Json

$created = Invoke-WebRequest -Uri "http://localhost:8082/api/incidents" -Method POST -Body $newIncident -ContentType "application/json" | Select-Object -ExpandProperty Content | ConvertFrom-Json
Write-Host "Created incident ID: $($created.id)" -ForegroundColor Cyan

Write-Host "`nAll tests completed!" -ForegroundColor Green
```

Run with: `.\test-service-b.ps1`

---

## 📝 Summary

| Tool | Difficulty | Best For |
|------|-----------|----------|
| **REST Client Extension** | ⭐ Easy | Quick tests, version control |
| **PowerShell** | ⭐⭐ Medium | Automation, scripting |
| **cURL** | ⭐⭐ Medium | Command line users |
| **Postman** | ⭐ Easy | Full-featured testing |
| **Browser** | ⭐ Very Easy | GET requests only |

**My Recommendation**: Start with **REST Client Extension** - it's the easiest and most VS Code-friendly!
