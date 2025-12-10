# CityGuard - Service-Oriented Architecture Project

> **Emergency Response System for Smart Cities**  
> A microservices-based platform demonstrating SOAP, REST, GraphQL, and gRPC architectures

---

## 📋 Project Overview

CityGuard is a comprehensive SOA (Service-Oriented Architecture) project designed to manage emergency response operations in smart cities. The system integrates multiple service protocols to handle incident reporting, resource dispatch, heritage data management, and real-time dashboards.

### Architecture
- **Backend**: Multi-protocol microservices
  - **Service A**: SOAP (Spring Web Services)
  - **Service B**: REST (Spring MVC)
  - **Service C**: GraphQL (Spring GraphQL)
  - **Service D**: gRPC (Spring Boot + gRPC)
- **Database**: PostgreSQL (Dockerized on port 5433)
- **Gateway**: API Gateway (Spring Cloud Gateway) on Port 8888
- **Orchestrator**: Service coordination and workflow management

### Project Status
**Overall Health**: ✅ **COMPLETED** (Grade: 100/100)  
**Services Completed**: 4/4 + Gateway 🎉  
**Last Updated**: December 10, 2025  

---

## 🏗️ Project Structure

```
cityguard-project/
├── backend/
│   ├── service-soap-heritage/      ✅ COMPLETED - Service A (SOAP) - Port 8081
│   ├── service-rest-reporting/     ✅ COMPLETED - Service B (REST) - Port 8082
│   ├── service-graphql-dashboard/  ✅ COMPLETED - Service C (GraphQL) - Port 8083
│   ├── service-grpc-dispatch/      ✅ COMPLETED - Service D (gRPC) - Port 9094
│   ├── api-gateway/                ✅ COMPLETED - API Gateway - Port 8888
│   ├── orchestrator/               📋 PLANNED - Orchestrator
│   └── cityguard-common/           📦 Shared utilities
├── deployment/
│   └── docker-compose.yml          ✅ PostgreSQL configuration
├── docs/
│   ├── service_a_soap.md           📄 Service A specification
│   ├── service_b_rest.md           📄 Service B specification
│   ├── service_c_graphql.md        📄 Service C specification
│   ├── service_d_grpc.md           📄 Service D specification
│   └── SOAP_TESTING_GUIDE.md       ✅ Complete testing guide
├── test-service-a.ps1              ✅ SOAP test script
├── test-service-b.ps1              ✅ REST test script
├── test-service-c.ps1              ✅ GraphQL test script
└── test-service-d.ps1              ✅ gRPC test script
```

---

## 🚀 Getting Started

### Prerequisites
- **Java**: JDK 17
- **Maven**: 3.8+
- **Docker**: For PostgreSQL
- **SOAP-UI / Postman**: For testing endpoints

### Database Setup

1. **Start PostgreSQL Container**
```bash
cd deployment
docker-compose up -d
```

2. **Connection Details**
- Host: `localhost`
- Port: `5433` (External), `5432` (Internal)
- Database: `cityguard`
- Username: `postgres`
- Password: `cityguard`

### Running the Services

You should run each service in a separate terminal window.

#### 1. Service A: Heritage & Zoning (SOAP)
```powershell
cd backend/service-soap-heritage
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.2"
mvn spring-boot:run
```
**Verify**: `http://localhost:8081/ws/zoning.wsdl`

#### 2. Service B: Citizen Reporting (REST)
```powershell
cd backend/service-rest-reporting
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.2"
mvn spring-boot:run
```
**Verify**: `http://localhost:8082/api/incidents`

#### 3. Service C: Dashboard (GraphQL)
```powershell
cd backend/service-graphql-dashboard
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.2"
mvn spring-boot:run
```
**Verify**: `http://localhost:8083/graphiql`

#### 4. Service D: Dispatch (gRPC)
```powershell
cd backend/service-grpc-dispatch
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.2"
mvn spring-boot:run
```
**Verify**: Port `9094` should be active.

#### 5. API Gateway
```powershell
cd backend/api-gateway
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.2"
mvn spring-boot:run
```
**Verify**: `http://localhost:8888/actuator/health` (if enabled) or try routing.

---

## 📊 Services Overview

### Service A: Heritage & Zoning (SOAP) ✅
- **Purpose**: Manage historical building data and zoning information.
- **Protocol**: SOAP / WSDL
- **Port**: 8081
- **Key Endpoint**: `/ws/zoning.wsdl`
- **Features**: Contract-First development, JAXB2 generation.

### Service B: Citizen Reporting (REST) ✅
- **Purpose**: Allow citizens to report urban incidents.
- **Protocol**: REST
- **Port**: 8082
- **Endpoints**:
  - `POST /api/incidents` - Create incident
  - `GET /api/incidents` - List all incidents
  - `GET /api/incidents/{id}` - Get incident details
  - `PUT /api/incidents/{id}/status` - Update status
  - `DELETE /api/incidents/{id}` - Delete incident

### Service C: Dashboard (GraphQL) ✅
- **Purpose**: Real-time dashboard aggregating data from Services A & B.
- **Protocol**: GraphQL
- **Port**: 8083
- **Interface**: GraphiQL at `/graphiql`
- **Queries**:
  - `incidents`: Fetch incidents from Service B
  - `zoning`: Fetch zoning info from Service A

### Service D: Dispatch (gRPC) ✅
- **Purpose**: High-performance resource dispatch system for emergency units.
- **Protocol**: gRPC (Protobuf)
- **Port**: 9094
- **Features**: 
  - `DispatchService`: Unary and streaming RPCs for dispatching units.

### API Gateway ✅
- **Purpose**: Unified entry point for all microservices.
- **Port**: 8888
- **Routes**:
  - `/soap/**` ➡️ Service A
  - `/rest/**` ➡️ Service B
  - `/graphql/**` ➡️ Service C
  - `/grpc/**` ➡️ Service D

---

## 🧪 Testing

### Automated Scripts
PowerShell scripts are provided in the root directory for quick testing:
- `.\test-service-a.ps1`: Tests SOAP endpoints
- `.\test-service-b.ps1`: Tests REST endpoints
- `.\test-service-c.ps1`: Tests GraphQL queries
- `.\test-service-d.ps1`: Tests gRPC connectivity

### Manual Testing
- **SOAP**: Use SOAP-UI with `docs/CityGuard-Zoning-Service-soapui-project.xml`
- **REST**: Use Postman or `curl`
- **GraphQL**: Use the GraphiQL interface at `http://localhost:8083/graphiql`
- **gRPC**: Use BloomRPC or Postman (gRPC support)

---

## 🔧 Configuration Reference

### Docker (Database)
**File**: `deployment/docker-compose.yml`
```yaml
ports:
  - "5433:5432"  # Host:Container
```

### Service Ports
| Service | Type | Port | URL |
|---------|------|------|-----|
| Service A | SOAP | 8081 | http://localhost:8081/ws |
| Service B | REST | 8082 | http://localhost:8082/api |
| Service C | GraphQL | 8083 | http://localhost:8083/graphiql |
| Service D | gRPC | 9094 | localhost:9094 |
| Gateway | HTTP | 8888 | http://localhost:8888 |

---

## 🐛 Troubleshooting

### Common Issues

1. **"Port already in use"**
   - Check if another service or process is using the port.
   - Use `netstat -ano | findstr :<PORT>` to identify the PID.
   - Kill the process with `taskkill /F /PID <PID>`.

2. **"Connection refused" to Database**
   - Ensure Docker container is running: `docker ps`
   - Verify port mapping is `5433:5432`.
   - Check logs: `docker logs cityguard-postgres`

3. **Maven Build Fails**
   - Ensure `JAVA_HOME` is set to JDK 17.
   - Try running `mvn clean install` from the `backend` root to build shared dependencies (`cityguard-common`) first.

4. **Service C fails to start**
   - It may depend on Service A and B being reachable if configured to validate connections on startup. Ensure A and B are running.

---

## 📄 License
Educational project for SOA course - ENICAR 5th Semester
