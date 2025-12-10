# Service D: Emergency Dispatch (gRPC)

## 1. Role (Rôle)
This is the "Red Phone" of the system. It handles high-criticality, real-time communications between the core system and emergency response units (Fire trucks, Police cars).

## 2. Goal (Objectif)
To ensure extremely low latency and high reliability when triggering alerts. REST overhead is too high for real-time streaming of unit positions or instant "Go" signals.

## 3. Functionality (Fonctionnalités)
- **TriggerAlert**: Instant notification to a specific unit.
- **StreamLocation**: Bi-directional streaming of unit coordinates (e.g., a fire truck moving towards the fire).

## 4. Structure & Architecture
- **Type**: gRPC (RPC Framework).
- **Technology**: `net.devh:grpc-spring-boot-starter`.
- **Protocol**: HTTP/2 + Protocol Buffers (Binary serialization).
- **Communication Style**: Unary, Server Streaming, Client Streaming, or Bi-directional Streaming.

## 5. File Settings & Configuration

### `pom.xml` Dependencies
```xml
<dependencies>
    <!-- gRPC Spring Boot Starter -->
    <dependency>
        <groupId>net.devh</groupId>
        <artifactId>grpc-spring-boot-starter</artifactId>
        <version>3.1.0.RELEASE</version>
    </dependency>
</dependencies>
```

### Key Files
1.  **`dispatch.proto`** (in `src/main/proto/`): Defines the service contract.
    ```protobuf
    syntax = "proto3";
    service DispatchService {
      rpc TriggerAlert (AlertRequest) returns (AlertResponse);
    }
    message AlertRequest {
      string incidentId = 1;
      string location = 2;
      string severity = 3;
    }
    ```
2.  **`DispatchService.java`**: The implementation class annotated with `@GrpcService`.
