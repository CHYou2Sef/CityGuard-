# Service D: Emergency Dispatch (gRPC)

This service handles emergency unit dispatch operations using gRPC.

## 📋 Prerequisites
- **Java 17** or higher
- **Maven 3.6+**
- **`JAVA_HOME`** environment variable must be set correctly

## 🏗️ Building

To build and generate Protobuf sources:
```bash
$env:JAVA_HOME="C:\Program Files\Java\jdk-17.0.2"
mvn clean compile
```

## 🚀 Running

To start the service:
```bash
$env:JAVA_HOME="C:\Program Files\Java\jdk-17.0.2"
mvn spring-boot:run
```

The gRPC server will start on port **9094**.

## 📡 Service Definition

### DispatchService
```protobuf
service DispatchService {
  rpc DispatchUnit (DispatchRequest) returns (DispatchResponse);
}

message DispatchRequest {
  string incidentId = 1;
  string unitType = 2;   // POLICE, FIRE, AMBULANCE
  string location = 3;
}

message DispatchResponse {
  string dispatchId = 1;
  string status = 2;     // DISPATCHED, PENDING, FAILED
  string eta = 3;        // e.g., "5 mins"
}
```

## 🧪 Testing

### Option 1: Using grpcurl (Recommended)

Install grpcurl:
```bash
choco install grpcurl
```

List available services:
```bash
grpcurl -plaintext localhost:9094 list
```

Call the DispatchUnit method:
```bash
grpcurl -plaintext -d "{\"incidentId\": \"INC-001\", \"unitType\": \"POLICE\", \"location\": \"123 Main Street\"}" localhost:9094 com.cityguard.grpc.DispatchService/DispatchUnit
```

Expected response:
```json
{
  "dispatchId": "uuid-here",
  "status": "DISPATCHED",
  "eta": "5 mins"
}
```

### Option 2: Using BloomRPC (GUI Tool)

1. Download from: https://github.com/bloomrpc/bloomrpc
2. Import the proto file: `src/main/proto/dispatch.proto`
3. Connect to: `localhost:9094`
4. Send a request with the following JSON:
```json
{
  "incidentId": "INC-001",
  "unitType": "POLICE",
  "location": "123 Main Street"
}
```

### Option 3: Quick Test Script

Run the provided test script:
```bash
powershell -ExecutionPolicy Bypass -File ..\..\test-service-d.ps1
```

## 🔧 Configuration

Configuration is in `src/main/resources/application.properties`:
```properties
spring.application.name=service-grpc-dispatch
grpc.server.port=9094
grpc.server.security.enabled=false
```

## 📁 Project Structure

```
service-grpc-dispatch/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/cityguard/grpc/
│       │       ├── DispatchServiceApplication.java
│       │       └── service/
│       │           └── DispatchServiceImpl.java
│       ├── proto/
│       │   └── dispatch.proto
│       └── resources/
│           └── application.properties
└── pom.xml
```

## 🔍 Troubleshooting

### JAVA_HOME not set
If you get "JAVA_HOME environment variable is not defined correctly":
```bash
$env:JAVA_HOME="C:\Program Files\Java\jdk-17.0.2"
```

### Port already in use
If port 9094 is already in use, change it in `application.properties`:
```properties
grpc.server.port=9095
```

### Generated classes not found
Run `mvn clean compile` to regenerate the Protobuf classes.

## 📚 Additional Resources

- [gRPC Documentation](https://grpc.io/docs/)
- [Protocol Buffers](https://developers.google.com/protocol-buffers)
- [grpc-spring-boot-starter](https://github.com/yidongnan/grpc-spring-boot-starter)

