# Service B: Incident Reporting API Documentation

## Base URL
```
http://localhost:8082/api
```

## Endpoints

### 1. Create Incident
**POST** `/incidents`

Creates a new incident report.

**Request Body:**
```json
{
  "type": "POTHOLE",
  "description": "Large pothole on Avenue Habib Bourguiba causing traffic issues",
  "latitude": 36.8065,
  "longitude": 10.1815,
  "address": "Avenue Habib Bourguiba",
  "governorate": "TUNIS",
  "city": "Tunis",
  "district": "Centre Ville",
  "reporterName": "Ahmed Ben Salah",
  "reporterPhone": "+216 20 123 456",
  "reporterEmail": "ahmed@email.tn"
}
```

**Response:** `201 Created`
```json
{
  "id": 1,
  "type": "POTHOLE",
  "description": "Large pothole on Avenue Habib Bourguiba causing traffic issues",
  "latitude": 36.8065,
  "longitude": 10.1815,
  "address": "Avenue Habib Bourguiba",
  "governorate": "TUNIS",
  "city": "Tunis",
  "district": "Centre Ville",
  "status": "REPORTED",
  "reporterName": "Ahmed Ben Salah",
  "reporterPhone": "+216 20 123 456",
  "reporterEmail": "ahmed@email.tn",
  "priority": "MEDIUM",
  "createdAt": "2025-12-10T05:30:00",
  "updatedAt": "2025-12-10T05:30:00",
  "resolvedAt": null,
  "fullAddress": "Avenue Habib Bourguiba, Tunis, Governorate of TUNIS"
}
```

---

### 2. Get Incident by ID
**GET** `/incidents/{id}`

Retrieves a specific incident.

**Example:** `GET /incidents/1`

**Response:** `200 OK`
```json
{
  "id": 1,
  "type": "POTHOLE",
  "description": "Large pothole...",
  "status": "REPORTED",
  ...
}
```

**Error Response:** `404 Not Found`
```json
{
  "status": 404,
  "message": "Incident not found with id: 999",
  "timestamp": "2025-12-10T05:30:00"
}
```

---

### 3. List Incidents (with Filters)
**GET** `/incidents`

Retrieves paginated list of incidents with optional filters.

**Query Parameters:**
- `type` - Filter by incident type (POTHOLE, FIRE, ACCIDENT, etc.)
- `status` - Filter by status (REPORTED, IN_PROGRESS, RESOLVED, CLOSED)
- `governorate` - Filter by Tunisian governorate (TUNIS, SFAX, etc.)
- `city` - Filter by city name
- `priority` - Filter by priority (URGENT, HIGH, MEDIUM, LOW)
- `page` - Page number (default: 0)
- `size` - Page size (default: 20, max: 100)
- `sort` - Sort field and direction (default: createdAt,desc)

**Examples:**
```
GET /incidents
GET /incidents?governorate=TUNIS
GET /incidents?status=REPORTED&page=0&size=10
GET /incidents?city=Sfax&type=POTHOLE
GET /incidents?priority=URGENT&sort=createdAt,desc
```

**Response:** `200 OK`
```json
{
  "content": [
    {
      "id": 1,
      "type": "POTHOLE",
      ...
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 20
  },
  "totalElements": 15,
  "totalPages": 1,
  "last": true,
  "first": true
}
```

---

### 4. Update Incident Status
**PUT** `/incidents/{id}/status`

Updates the status of an incident.

**Request Body:**
```json
{
  "status": "IN_PROGRESS",
  "notes": "Maintenance team dispatched"
}
```

**Response:** `200 OK`
```json
{
  "id": 1,
  "status": "IN_PROGRESS",
  "updatedAt": "2025-12-10T06:00:00",
  ...
}
```

---

### 5. Delete Incident
**DELETE** `/incidents/{id}`

Deletes an incident.

**Response:** `204 No Content`

---

### 6. Get Statistics
**GET** `/incidents/stats`

Retrieves incident statistics grouped by status, governorate, and type.

**Response:** `200 OK`
```json
{
  "total": 15,
  "byStatus": {
    "REPORTED": 10,
    "IN_PROGRESS": 3,
    "RESOLVED": 2
  },
  "byGovernorate": {
    "TUNIS": 3,
    "SFAX": 3,
    "SOUSSE": 2,
    "BIZERTE": 2,
    "KAIROUAN": 2,
    "ARIANA": 2,
    "MONASTIR": 1
  },
  "byType": {
    "POTHOLE": 3,
    "WATER_LEAK": 1,
    "FIRE": 1,
    "ACCIDENT": 1,
    ...
  }
}
```

---

## Data Models

### Incident Types
- `POTHOLE` - Pothole
- `STREET_LIGHTING` - Street Lighting Issue
- `WATER_LEAK` - Water Leak
- `SEWAGE_ISSUE` - Sewage Problem
- `FIRE` - Fire
- `ACCIDENT` - Traffic Accident
- `VANDALISM` - Vandalism
- `ILLEGAL_DUMPING` - Illegal Dumping
- `POLLUTION` - Pollution
- `TREE_FALLEN` - Fallen Tree
- `FLOOD` - Flooding
- `GARBAGE_COLLECTION` - Garbage Collection Issue
- `STRAY_ANIMALS` - Stray Animals
- `NOISE_COMPLAINT` - Noise Complaint

### Incident Status
- `REPORTED` - Newly reported
- `IN_PROGRESS` - Being addressed
- `RESOLVED` - Fixed/resolved
- `CLOSED` - Closed
- `REJECTED` - Rejected

### Priority Levels
- `URGENT` - Requires immediate attention
- `HIGH` - High priority
- `MEDIUM` - Medium priority
- `LOW` - Low priority

### Tunisian Governorates
All 24 Tunisian governorates are supported:
- Northern: TUNIS, ARIANA, BEN_AROUS, MANOUBA, NABEUL, ZAGHOUAN, BIZERTE
- Northwestern: BEJA, JENDOUBA, KEF, SILIANA
- Central: KAIROUAN, KASSERINE, SIDI_BOUZID, SOUSSE, MONASTIR, MAHDIA, SFAX
- Southern: GABES, MEDENINE, TATAOUINE, GAFSA, TOZEUR, KEBILI

---

## Validation Rules

### Phone Number
- Format: `+216 XX XXX XXX`
- Example: `+216 20 123 456`

### Coordinates (Tunisia)
- Latitude: 30.0 to 38.0
- Longitude: 7.0 to 12.0

### Description
- Minimum: 10 characters
- Maximum: 1000 characters

---

## Testing with Postman/Thunder Client

### 1. Create New Incident
```
POST http://localhost:8082/api/incidents
Content-Type: application/json

{
  "type": "POTHOLE",
  "description": "Dangerous pothole on main road",
  "latitude": 36.8065,
  "longitude": 10.1815,
  "address": "Avenue Habib Bourguiba",
  "governorate": "TUNIS",
  "city": "Tunis",
  "reporterName": "Test User",
  "reporterPhone": "+216 20 123 456"
}
```

### 2. Get All Incidents
```
GET http://localhost:8082/api/incidents
```

### 3. Filter by Governorate
```
GET http://localhost:8082/api/incidents?governorate=TUNIS
```

### 4. Update Status
```
PUT http://localhost:8082/api/incidents/1/status
Content-Type: application/json

{
  "status": "IN_PROGRESS"
}
```

### 5. Get Statistics
```
GET http://localhost:8082/api/incidents/stats
```

---

## Error Responses

### Validation Error (400)
```json
{
  "status": 400,
  "message": "Validation failed",
  "errors": {
    "description": "Description is required",
    "latitude": "Latitude must be valid for Tunisia"
  },
  "timestamp": "2025-12-10T05:30:00"
}
```

### Not Found (404)
```json
{
  "status": 404,
  "message": "Incident not found with id: 999",
  "timestamp": "2025-12-10T05:30:00"
}
```

### Server Error (500)
```json
{
  "status": 500,
  "message": "An unexpected error occurred",
  "timestamp": "2025-12-10T05:30:00"
}
```

---

## CORS Configuration
CORS is enabled for all origins (`*`) to support future frontend integration.

---

## Database
- **Table**: `incidents`
- **Database**: `cityguard` (shared with Service A)
- **Port**: 5433 (PostgreSQL Docker)
- **Test Data**: 15 pre-loaded Tunisian incidents

---

## Next Steps
1. Test all endpoints with Postman
2. Create Postman collection for team sharing
3. Add to API Gateway (future)
4. Build frontend interface (future)
