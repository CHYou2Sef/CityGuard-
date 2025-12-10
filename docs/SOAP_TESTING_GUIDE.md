# SOAP Service Testing Guide

## Overview
This guide explains how to test the CityGuard Zoning SOAP service using SOAP-UI and manage test data using your database extension.

## Database Connection Details
- **Host**: `localhost`
- **Port**: `5433`
- **Database**: `cityguard`
- **User**: `postgres`
- **Password**: `cityguard`
- **Table**: `zoning_info`

---

## CRUD Operations for Test Data

### 1. CREATE (Insert Test Data)

#### Using Database Extension
1. Connect to the database using the credentials above
2. Open a new SQL query window
3. Run the test data script:

```sql
-- Insert a new test record
INSERT INTO zoning_info (location_id, zone_type, construction_year, flammable_db_risk, flood_risk) 
VALUES ('LOC-TEST-001', 'RESIDENTIAL', 2023, false, false);
```

#### Bulk Insert
Use the provided `test-data.sql` file located at:
`backend/service-soap-heritage/src/test/resources/test-data.sql`

To execute it:
```sql
-- Copy and paste the entire content of test-data.sql into your SQL query window
-- Or use the database extension's "Execute SQL File" feature
```

---

### 2. READ (Query Test Data)

#### View All Records
```sql
SELECT * FROM zoning_info;
```

#### View Specific Record
```sql
SELECT * FROM zoning_info WHERE location_id = 'LOC-001';
```

#### Filter by Zone Type
```sql
SELECT * FROM zoning_info WHERE zone_type = 'INDUSTRIAL_HEAVY';
```

#### Filter by Risk Levels
```sql
-- High risk locations (both risks true)
SELECT * FROM zoning_info 
WHERE flammable_db_risk = true AND flood_risk = true;

-- Low risk locations (both risks false)
SELECT * FROM zoning_info 
WHERE flammable_db_risk = false AND flood_risk = false;
```

#### Count Records by Zone Type
```sql
SELECT zone_type, COUNT(*) as count 
FROM zoning_info 
GROUP BY zone_type 
ORDER BY count DESC;
```

---

### 3. UPDATE (Modify Test Data)

#### Update a Single Record
```sql
-- Update zone type
UPDATE zoning_info 
SET zone_type = 'COMMERCIAL' 
WHERE location_id = 'LOC-001';

-- Update risk levels
UPDATE zoning_info 
SET flammable_db_risk = true, flood_risk = true 
WHERE location_id = 'LOC-002';

-- Update construction year
UPDATE zoning_info 
SET construction_year = 2024 
WHERE location_id = 'LOC-003';
```

#### Update Multiple Records
```sql
-- Set all residential zones to low risk
UPDATE zoning_info 
SET flammable_db_risk = false, flood_risk = false 
WHERE zone_type = 'RESIDENTIAL';
```

---

### 4. DELETE (Remove Test Data)

#### Delete a Single Record
```sql
DELETE FROM zoning_info WHERE location_id = 'LOC-TEST-001';
```

#### Delete by Zone Type
```sql
DELETE FROM zoning_info WHERE zone_type = 'COMMERCIAL';
```

#### Delete All Test Data (Use with caution!)
```sql
DELETE FROM zoning_info;
```

#### Delete and Reset Auto-increment (if applicable)
```sql
TRUNCATE TABLE zoning_info;
```

---

## SOAP-UI Testing

### Setup
1. Open SOAP-UI
2. Import the project file: `docs/CityGuard-Zoning-Service-soapui-project.xml`
3. Ensure the service is running on `http://localhost:8081/ws`

### Test Cases Included

#### Test 1: Valid Residential Location
- **Location ID**: `LOC-001`
- **Expected**: Returns residential zone with low risk
- **Request**:
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:zon="http://cityguard.com/soap/zoning">
   <soapenv:Header/>
   <soapenv:Body>
      <zon:getZoningRequest>
         <zon:locationId>LOC-001</zon:locationId>
      </zon:getZoningRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

#### Test 2: Industrial Heavy Risk
- **Location ID**: `LOC-003`
- **Expected**: Returns industrial zone with high risks (both true)

#### Test 3: Historical Zone
- **Location ID**: `LOC-005`
- **Expected**: Returns historical zone from 1850

#### Test 4: Location Not Found
- **Location ID**: `LOC-999`
- **Expected**: Returns "UNKNOWN" zone type

#### Test 5: All Risks True
- **Location ID**: `LOC-011`
- **Expected**: Returns zone with both risks set to true

#### Test 6: Commercial Zone
- **Location ID**: `LOC-007`
- **Expected**: Returns commercial zone

### Manual Testing with SOAP-UI

1. **Load Test Data**: Execute `test-data.sql` in your database
2. **Start Service**: Ensure the Spring Boot application is running
3. **Run Tests**: 
   - Right-click on any test case in SOAP-UI
   - Select "Run"
   - Verify the response matches expected data
4. **Modify Data**: Use SQL UPDATE commands to change data
5. **Re-run Tests**: Verify SOAP responses reflect the changes

### Creating Custom Test Cases

To create a new test case in SOAP-UI:

1. Right-click on the `getZoning` operation
2. Select "New Request"
3. Name your test case
4. Modify the `locationId` in the request:
```xml
<zon:locationId>YOUR-LOCATION-ID</zon:locationId>
```
5. Click the green play button to execute

---

## Testing Workflow

### Recommended Testing Sequence

1. **Setup Phase**
   - Load test data using `test-data.sql`
   - Verify data in database: `SELECT * FROM zoning_info;`

2. **Basic Tests**
   - Run Test 1-3 (valid locations)
   - Verify responses match database records

3. **Edge Case Tests**
   - Run Test 4 (not found scenario)
   - Verify "UNKNOWN" response

4. **Data Modification Tests**
   - Update a record in database
   - Re-run corresponding SOAP test
   - Verify response reflects changes

5. **Cleanup**
   - Delete test records if needed
   - Reset to initial state

### Example Testing Scenario

```sql
-- 1. Create a test location
INSERT INTO zoning_info (location_id, zone_type, construction_year, flammable_db_risk, flood_risk) 
VALUES ('LOC-DEMO', 'RESIDENTIAL', 2023, false, false);

-- 2. Test with SOAP-UI (use LOC-DEMO as locationId)

-- 3. Update the location to high risk
UPDATE zoning_info 
SET flammable_db_risk = true, flood_risk = true 
WHERE location_id = 'LOC-DEMO';

-- 4. Re-test with SOAP-UI (verify risks are now true)

-- 5. Cleanup
DELETE FROM zoning_info WHERE location_id = 'LOC-DEMO';
```

---

## Troubleshooting

### Common Issues

1. **Connection Refused**
   - Verify service is running: Check `http://localhost:8081/ws/zoning.wsdl`
   - Check application logs for errors

2. **Empty Response**
   - Verify location_id exists in database
   - Check for typos in location_id

3. **Database Connection Failed**
   - Verify Docker container is running: `docker ps`
   - Check port 5433 is not blocked
   - Verify credentials are correct

4. **WSDL Not Found**
   - Ensure application started successfully
   - Check for port conflicts on 8081

---

## Quick Reference

### Essential SQL Commands
```sql
-- View all data
SELECT * FROM zoning_info;

-- Add test record
INSERT INTO zoning_info VALUES ('LOC-XXX', 'RESIDENTIAL', 2023, false, false);

-- Update record
UPDATE zoning_info SET zone_type = 'COMMERCIAL' WHERE location_id = 'LOC-XXX';

-- Delete record
DELETE FROM zoning_info WHERE location_id = 'LOC-XXX';

-- Clear all data
TRUNCATE TABLE zoning_info;
```

### SOAP Endpoint
- **WSDL**: `http://localhost:8081/ws/zoning.wsdl`
- **Endpoint**: `http://localhost:8081/ws`
- **Namespace**: `http://cityguard.com/soap/zoning`

### Test Data Location
- **SQL File**: `backend/service-soap-heritage/src/test/resources/test-data.sql`
- **SOAP-UI Project**: `docs/CityGuard-Zoning-Service-soapui-project.xml`
