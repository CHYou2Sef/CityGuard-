package com.cityguard.grpc.service;

import com.cityguard.grpc.DispatchRequest;
import com.cityguard.grpc.DispatchResponse;
import com.cityguard.grpc.DispatchServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@GrpcService
public class DispatchServiceImpl extends DispatchServiceGrpc.DispatchServiceImplBase {

    @Override
    public void dispatchUnit(DispatchRequest request, StreamObserver<DispatchResponse> responseObserver) {
        log.info("Received dispatch request for Incident: {}, Unit: {}, Location: {}",
                request.getIncidentId(), request.getUnitType(), request.getLocation());

        // Simulate processing logic
        String dispatchId = UUID.randomUUID().toString();
        String status = "DISPATCHED";
        String eta = "5 mins"; // Mocked ETA

        DispatchResponse response = DispatchResponse.newBuilder()
                .setDispatchId(dispatchId)
                .setStatus(status)
                .setEta(eta)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
        log.info("Dispatch successful. ID: {}", dispatchId);
    }
}
