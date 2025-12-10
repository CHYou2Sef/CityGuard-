# Service B Testing Guide

## 🗄️ Database Extension (Same as SOAP Service)

### Connection Info
```
Host: localhost
Port: 5433
Database: cityguard
User: postgres
Password: cityguard
```

### Quick SQL Commands

#### View All Incidents
```sql
SELECT * FROM incidents ORDER BY created_at DESC;
```

#### Count by Governorate
```sql
SELECT governorate, COUNT(*) as total 
FROM incidents 
GROUP BY governorate 
ORDER BY total DESC;
```

#### View Urgent Incidents
```sql
SELECT id, type, description, city, status, priority 
FROM incidents 
WHERE priority = 'URGENT';
```

#### Add New Incident
```sql
INSERT INTO incidents (type, description, latitude, longitude, address, governorate, city, status, reporter_name, reporter_phone, priority) 
VALUES (
  'POTHOLE', 
  'Dangerous pothole on main road', 
  36.8100, 
  10.1800, 
  'Avenue de France', 
  'TUNIS', 
  'Tunis', 
  'REPORTED', 
  'Test User', 
  '+216 20 999 888', 
  'MEDIUM'
);
```

#### Update Incident Status
```sql
UPDATE incidents 
SET status = 'IN_PROGRESS', 
    updated_at = CURRENT_TIMESTAMP 
WHERE id = 1;
```

#### Delete Test Incident
```sql
DELETE FROM incidents WHERE id = 999;
```

---

## 🚀 Thunder Client (VS Code Extension)

### Installation
1. Open VS Code
2. Go to Extensions (Ctrl+Shift+X)
3. Search "Thunder Client"
4. Click Install

### Import Collection
1. Open Thunder Client (lightning icon in sidebar)
2. Click "Collections"
3. Click "Menu" (three dots) → "Import"
4. Select: `docs/thunder-client-collection.json`

### Ready-to-Use Requests
- ✅ Create Incident (3 examples)
- ✅ Get All Incidents
- ✅ Get by ID
- ✅ Update Status
- ✅ Delete Incident
- ✅ Filter by Governorate/City/Type/Status/Priority
- ✅ Pagination
- ✅ Statistics

---

## 📮 Postman (Alternative)

### Installation
Download from: https://www.postman.com/downloads/

### Quick Start

#### 1. Create New Request

**GET All Incidents**
```
GET http://localhost:8082/api/incidents
```

**POST Create Incident**
```
POST http://localhost:8082/api/incidents
Content-Type: application/json

{
  "type": "POTHOLE",
  "description": "Large pothole on Avenue Habib Bourguiba",
  "latitude": 36.8065,
  "longitude": 10.1815,
  "governorate": "TUNIS",
  "city": "Tunis",
  "reporterPhone": "+216 20 123 456"
}
```

**PUT Update Status**
```
PUT http://localhost:8082/api/incidents/1/status
Content-Type: application/json

{
  "status": "IN_PROGRESS"
}
```

---

## 🧪 Testing Workflow

### 1. Check Database
```sql
-- See current incidents
SELECT COUNT(*) FROM incidents;
SELECT * FROM incidents LIMIT 5;
```

### 2. Test REST API

**Get All (Thunder Client/Postman)**
```
GET http://localhost:8082/api/incidents
```

**Create New**
```
POST http://localhost:8082/api/incidents
{
  "type": "FIRE",
  "description": "Test fire incident",
  "latitude": 36.8,
  "longitude": 10.2,
  "city": "Tunis",
  "reporterPhone": "+216 20 123 456"
}
```

### 3. Verify in Database
```sql
-- Check if new incident was created
SELECT * FROM incidents ORDER BY created_at DESC LIMIT 1;
```

### 4. Update via API
```
PUT http://localhost:8082/api/incidents/{id}/status
{
  "status": "RESOLVED"
}
```

### 5. Verify Update
```sql
SELECT id, type, status, updated_at 
FROM incidents 
WHERE id = {id};
```

---

## 📊 Useful Queries

### Statistics
```sql
-- Count by status
SELECT status, COUNT(*) as count 
FROM incidents 
GROUP BY status;

-- Count by type
SELECT type, COUNT(*) as count 
FROM incidents 
GROUP BY type 
ORDER BY count DESC;

-- Incidents per city
SELECT city, COUNT(*) as count 
FROM incidents 
WHERE city IS NOT NULL 
GROUP BY city 
ORDER BY count DESC;
```

### Filters
```sql
-- Tunis incidents
SELECT * FROM incidents WHERE governorate = 'TUNIS';

-- Urgent priority
SELECT * FROM incidents WHERE priority = 'URGENT';

-- Reported status
SELECT * FROM incidents WHERE status = 'REPORTED';

-- Recent incidents (last 24 hours)
SELECT * FROM incidents 
WHERE created_at > NOW() - INTERVAL '24 hours' 
ORDER BY created_at DESC;
```

---

## 🎯 Quick Reference

### REST Endpoints
```
GET    /api/incidents              - List all
GET    /api/incidents/{id}         - Get one
POST   /api/incidents              - Create
PUT    /api/incidents/{id}/status  - Update status
DELETE /api/incidents/{id}         - Delete
GET    /api/incidents/stats        - Statistics
```

### Query Parameters
```
?governorate=TUNIS
?city=Sfax
?type=POTHOLE
?status=REPORTED
?priority=URGENT
?page=0&size=20
```

### Incident Types
```
POTHOLE, STREET_LIGHTING, WATER_LEAK, SEWAGE_ISSUE,
FIRE, ACCIDENT, VANDALISM, ILLEGAL_DUMPING,
POLLUTION, TREE_FALLEN, FLOOD,
GARBAGE_COLLECTION, STRAY_ANIMALS, NOISE_COMPLAINT
```

### Tunisian Phone Format
```
+216 XX XXX XXX
Example: +216 20 123 456
```

---

## 💡 Tips

1. **Database First**: Check data in DB extension before testing API
2. **Thunder Client**: Faster for quick tests (built into VS Code)
3. **Postman**: Better for complex collections and team sharing
4. **Validation**: Test with invalid data to see error responses
5. **Pagination**: Use `?page=0&size=5` to test with small results

---

## 🔗 Resources

- **API Documentation**: `docs/SERVICE_B_API_DOCUMENTATION.md`
- **Thunder Collection**: `docs/thunder-client-collection.json`
- **Test Data SQL**: `backend/service-rest-reporting/src/main/resources/data.sql`
