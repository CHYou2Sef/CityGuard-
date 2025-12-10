package com.cityguard.grpc.client;

import com.cityguard.grpc.DispatchRequest;
import com.cityguard.grpc.DispatchResponse;
import com.cityguard.grpc.DispatchServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class DispatchClient {

    public static void main(String[] args) {
        // Create a channel to connect to the server
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 9094)
                .usePlaintext()
                .build();

        try {
            // Create a blocking stub
            DispatchServiceGrpc.DispatchServiceBlockingStub stub = DispatchServiceGrpc.newBlockingStub(channel);

            // Create a request
            DispatchRequest request = DispatchRequest.newBuilder()
                    .setIncidentId("INC-001")
                    .setUnitType("POLICE")
                    .setLocation("123 Main Street, Downtown")
                    .build();

            log.info("Sending dispatch request: {}", request);

            // Call the service
            DispatchResponse response = stub.dispatchUnit(request);

            // Print the response
            log.info("Received response:");
            log.info("  Dispatch ID: {}", response.getDispatchId());
            log.info("  Status: {}", response.getStatus());
            log.info("  ETA: {}", response.getEta());

        } catch (Exception e) {
            log.error("Error calling gRPC service", e);
        } finally {
            // Shutdown the channel
            channel.shutdown();
        }
    }
}
