package com.cityguard.orchestrator.service;

import com.cityguard.orchestrator.client.SoapClient;
import com.cityguard.soap.zoning.ZoningInfo;
import com.cityguard.grpc.DispatchServiceGrpc;
import com.cityguard.grpc.DispatchRequest;
import com.cityguard.grpc.DispatchResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class WorkflowService {

    private final SoapClient soapClient;
    private final WebClient.Builder webClientBuilder;
    private final DispatchServiceGrpc.DispatchServiceBlockingStub dispatchClient;

    @Value("${services.rest.url}")
    private String restServiceUrl;

    @Value("${services.graphql.url}")
    private String graphqlServiceUrl;

    public Map<String, Object> processIncident(Map<String, Object> incidentData) {
        log.info("Starting workflow for incident: {}", incidentData);
        Map<String, Object> workflowResult = new HashMap<>();

        try {
            // 1. Check Zoning (SOAP) check if locationId exists
            String locationId = (String) incidentData.getOrDefault("locationId", "LOC-UNKNOWN");
            log.info("Step 1: Checking Zoning for Location {}", locationId);
            ZoningInfo zoning = null;
            try {
                zoning = soapClient.getZoningInfo(locationId);
                workflowResult.put("zoning", zoning);
                log.info("Zoning Info: Type={}, Flammable={}", zoning.getZoneType(), zoning.isFlammableDbRisk());
            } catch (Exception e) {
                log.warn("Zoning check failed (non-critical): {}", e.getMessage());
                workflowResult.put("zoning", "Unavailable");
            }

            // 2. Create Incident (REST)
            log.info("Step 2: Creating Incident via REST");
            // Enhance data with zoning info if desired
            Map<String, Object> createdIncident = webClientBuilder.build()
                    .post()
                    .uri(restServiceUrl)
                    .bodyValue(incidentData)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block(); // Blocking for simplicity in this orchestration flow

            workflowResult.put("incident", createdIncident);
            String incidentId = createdIncident != null ? createdIncident.get("id").toString() : "UNKNOWN";
            log.info("Incident Created. ID: {}", incidentId);

            // 3. Dispatch Unit (gRPC)
            log.info("Step 3: Dispatching Unit via gRPC");
            try {
                DispatchRequest dispatchRequest = DispatchRequest.newBuilder()
                        .setIncidentId(incidentId)
                        .setUnitType("POLICE") // Logic could be dynamic based on incident type
                        .setLocation((String) incidentData.get("address"))
                        .build();

                DispatchResponse dispatchResponse = dispatchClient.dispatchUnit(dispatchRequest);
                workflowResult.put("dispatch", Map.of(
                        "id", dispatchResponse.getDispatchId(),
                        "status", dispatchResponse.getStatus(),
                        "eta", dispatchResponse.getEta()));
                log.info("Dispatch Sent. Status: {}, ETA: {}", dispatchResponse.getStatus(), dispatchResponse.getEta());
            } catch (Exception e) {
                log.error("Dispatch Failed: {}", e.getMessage());
                workflowResult.put("dispatch", "Failed: " + e.getMessage());
            }

            // 4. Update Dashboard (GraphQL) - Optional / Fire and Forget
            // (Skipped for brevity/complexity of GraphQL mutations mostly usually done by
            // frontend,
            // but we could query to verify)

            workflowResult.put("status", "Workflow Completed");

        } catch (Exception e) {
            log.error("Workflow Failed", e);
            workflowResult.put("status", "Failed: " + e.getMessage());
            throw new RuntimeException("Workflow failed", e);
        }

        return workflowResult;
    }
}
