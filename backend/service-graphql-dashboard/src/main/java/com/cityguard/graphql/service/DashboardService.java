package com.cityguard.graphql.service;

import com.cityguard.graphql.model.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Dashboard Service
 * 
 * This service implements the business logic for GraphQL queries and mutations.
 * It aggregates data from multiple sources:
 * - Service B (REST): Incident data
 * - Service A (SOAP): Zoning information
 * - Direct database access: Statistics
 * 
 * Key Responsibilities:
 * 1. Fetch data from Service B REST API
 * 2. Fetch data from Service A SOAP API
 * 3. Transform data to GraphQL models
 * 4. Aggregate and calculate statistics
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DashboardService {

    @Value("${service.rest.url}")
    private String restServiceUrl;

    @Value("${service.soap.url}")
    private String soapServiceUrl;

    private final WebClient.Builder webClientBuilder;

    /**
     * Get incidents with optional filters
     * Calls Service B REST API
     */
    public List<Incident> getIncidents(String governorate, String city, String type,
            String status, String priority, Integer limit) {
        log.info("Fetching incidents: gov={}, city={}, type={}, status={}, priority={}, limit={}",
                governorate, city, type, status, priority, limit);

        // Build query parameters
        StringBuilder url = new StringBuilder(restServiceUrl + "/api/incidents?");
        if (governorate != null)
            url.append("governorate=").append(governorate).append("&");
        if (city != null)
            url.append("city=").append(city).append("&");
        if (type != null)
            url.append("type=").append(type).append("&");
        if (status != null)
            url.append("status=").append(status).append("&");
        if (priority != null)
            url.append("priority=").append(priority).append("&");
        if (limit != null)
            url.append("size=").append(limit);

        try {
            // Call Service B REST API
            var response = webClientBuilder.build()
                    .get()
                    .uri(url.toString())
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            // Extract incidents from paginated response
            List<Map<String, Object>> content = (List<Map<String, Object>>) response.get("content");

            return content.stream()
                    .map(this::mapToIncident)
                    .collect(Collectors.toList());

        } catch (Exception e) {
            log.error("Error fetching incidents from Service B", e);
            return Collections.emptyList();
        }
    }

    /**
     * Get incident by ID
     */
    public Incident getIncidentById(String id) {
        log.info("Fetching incident by ID: {}", id);

        try {
            Map<String, Object> response = webClientBuilder.build()
                    .get()
                    .uri(restServiceUrl + "/api/incidents/" + id)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            return mapToIncident(response);

        } catch (Exception e) {
            log.error("Error fetching incident {} from Service B", id, e);
            return null;
        }
    }

    /**
     * Get incidents by governorate
     */
    public List<Incident> getIncidentsByGovernorate(String governorate) {
        return getIncidents(governorate, null, null, null, null, 100);
    }

    /**
     * Get urgent incidents
     */
    public List<Incident> getUrgentIncidents() {
        return getIncidents(null, null, null, null, "URGENT", 50);
    }

    /**
     * Get recent incidents
     */
    public List<Incident> getRecentIncidents(Integer hours) {
        log.info("Fetching incidents from last {} hours", hours);

        // For simplicity, get all recent incidents and filter
        // In production, you'd pass a timestamp filter to Service B
        List<Incident> allIncidents = getIncidents(null, null, null, null, null, 100);

        LocalDateTime cutoff = LocalDateTime.now().minusHours(hours);

        return allIncidents.stream()
                .filter(inc -> {
                    try {
                        LocalDateTime created = LocalDateTime.parse(
                                inc.getTimestamps().getCreatedAt(),
                                DateTimeFormatter.ISO_DATE_TIME);
                        return created.isAfter(cutoff);
                    } catch (Exception e) {
                        return false;
                    }
                })
                .collect(Collectors.toList());
    }

    /**
     * Get zoning information from Service A (SOAP)
     * TODO: Implement SOAP client for Service A
     */
    public ZoningInfo getZoningInfo(String locationId) {
        log.info("Fetching zoning info for location: {}", locationId);

        // For now, return mock data
        // In production, call Service A SOAP endpoint
        ZoningInfo info = new ZoningInfo();
        info.setLocationId(locationId);
        info.setZoneType("RESIDENTIAL");
        info.setConstructionYear(1990);
        info.setFlammableDbRisk(false);
        info.setFloodRisk(false);
        info.setRiskLevel("LOW");

        return info;
    }

    /**
     * Get dashboard statistics
     */
    public DashboardStats getDashboardStats() {
        log.info("Fetching dashboard statistics");

        try {
            // Call Service B stats endpoint
            Map<String, Object> stats = webClientBuilder.build()
                    .get()
                    .uri(restServiceUrl + "/api/incidents/stats")
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            DashboardStats dashboardStats = new DashboardStats();
            dashboardStats.setTotalIncidents(((Number) stats.get("total")).intValue());

            // Count urgent incidents
            List<Incident> urgentList = getUrgentIncidents();
            dashboardStats.setUrgentIncidents(urgentList.size());

            // Map status counts
            Map<String, Integer> byStatus = (Map<String, Integer>) stats.get("byStatus");
            List<StatusCount> statusCounts = byStatus.entrySet().stream()
                    .map(e -> new StatusCount(e.getKey(), e.getValue()))
                    .collect(Collectors.toList());
            dashboardStats.setIncidentsByStatus(statusCounts);

            // Map governorate counts
            Map<String, Integer> byGov = (Map<String, Integer>) stats.get("byGovernorate");
            List<GovernorateCount> govCounts = byGov.entrySet().stream()
                    .map(e -> new GovernorateCount(e.getKey(), e.getValue()))
                    .collect(Collectors.toList());
            dashboardStats.setIncidentsByGovernorate(govCounts);

            // Map type counts
            Map<String, Integer> byType = (Map<String, Integer>) stats.get("byType");
            List<TypeCount> typeCounts = byType.entrySet().stream()
                    .map(e -> new TypeCount(e.getKey(), e.getValue()))
                    .collect(Collectors.toList());
            dashboardStats.setIncidentsByType(typeCounts);

            // Get recent incidents
            List<Incident> recent = getRecentIncidents(24);
            dashboardStats.setRecentIncidents(recent.stream().limit(5).collect(Collectors.toList()));

            return dashboardStats;

        } catch (Exception e) {
            log.error("Error fetching dashboard stats", e);
            return new DashboardStats();
        }
    }

    /**
     * Create incident via Service B
     */
    public Incident createIncident(IncidentInput input) {
        log.info("Creating incident: type={}, city={}", input.getType(), input.getCity());

        try {
            Map<String, Object> response = webClientBuilder.build()
                    .post()
                    .uri(restServiceUrl + "/api/incidents")
                    .bodyValue(input)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            return mapToIncident(response);

        } catch (Exception e) {
            log.error("Error creating incident", e);
            throw new RuntimeException("Failed to create incident: " + e.getMessage());
        }
    }

    /**
     * Update incident status
     */
    public Incident updateIncidentStatus(String id, String status) {
        log.info("Updating incident {} to status {}", id, status);

        try {
            Map<String, String> statusUpdate = Map.of("status", status);

            Map<String, Object> response = webClientBuilder.build()
                    .put()
                    .uri(restServiceUrl + "/api/incidents/" + id + "/status")
                    .bodyValue(statusUpdate)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            return mapToIncident(response);

        } catch (Exception e) {
            log.error("Error updating incident status", e);
            throw new RuntimeException("Failed to update incident: " + e.getMessage());
        }
    }

    /**
     * Map REST API response to GraphQL Incident model
     */
    private Incident mapToIncident(Map<String, Object> data) {
        Incident incident = new Incident();
        incident.setId(String.valueOf(data.get("id")));
        incident.setType(String.valueOf(data.get("type")));
        incident.setDescription(String.valueOf(data.get("description")));
        incident.setStatus(String.valueOf(data.get("status")));
        incident.setPriority(String.valueOf(data.get("priority")));

        // Map location
        Location location = new Location();
        location.setLatitude((Double) data.get("latitude"));
        location.setLongitude((Double) data.get("longitude"));
        location.setAddress((String) data.get("address"));
        location.setGovernorate((String) data.get("governorate"));
        location.setCity((String) data.get("city"));
        location.setDistrict((String) data.get("district"));
        location.setFullAddress((String) data.get("fullAddress"));
        incident.setLocation(location);

        // Map reporter
        Reporter reporter = new Reporter();
        reporter.setName((String) data.get("reporterName"));
        reporter.setPhone((String) data.get("reporterPhone"));
        reporter.setEmail((String) data.get("reporterEmail"));
        incident.setReporter(reporter);

        // Map timestamps
        Timestamps timestamps = new Timestamps();
        timestamps.setCreatedAt((String) data.get("createdAt"));
        timestamps.setUpdatedAt((String) data.get("updatedAt"));
        timestamps.setResolvedAt((String) data.get("resolvedAt"));
        incident.setTimestamps(timestamps);

        return incident;
    }
}
