package com.cityguard.graphql.resolver;

import com.cityguard.graphql.model.*;
import com.cityguard.graphql.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * GraphQL Query Resolver
 * 
 * This class handles all GraphQL queries (read operations).
 * Each method is mapped to a query defined in schema.graphqls.
 * 
 * How it works:
 * 1. @QueryMapping annotation maps method to GraphQL query
 * 2. Method name must match query name in schema (or use name parameter)
 * 3. @Argument annotation maps GraphQL arguments to method parameters
 * 4. Return type must match GraphQL schema type
 * 
 * Example:
 * GraphQL Query: incidents(governorate: TUNIS, limit: 10)
 * Maps to: incidents(String governorate, Integer limit)
 */
@Controller
@RequiredArgsConstructor
public class QueryResolver {

    private final DashboardService dashboardService;

    /**
     * Get all incidents with optional filters
     * 
     * GraphQL Query:
     * query {
     * incidents(governorate: TUNIS, status: REPORTED, limit: 10) {
     * id
     * type
     * location { city }
     * }
     * }
     * 
     * @param governorate Filter by Tunisian governorate
     * @param city        Filter by city name
     * @param type        Filter by incident type
     * @param status      Filter by incident status
     * @param priority    Filter by priority level
     * @param limit       Maximum number of results (default: 20)
     * @return List of incidents matching filters
     */
    @QueryMapping
    public List<Incident> incidents(
            @Argument String governorate,
            @Argument String city,
            @Argument String type,
            @Argument String status,
            @Argument String priority,
            @Argument Integer limit) {

        return dashboardService.getIncidents(governorate, city, type, status, priority, limit);
    }

    /**
     * Get a single incident by ID
     * 
     * GraphQL Query:
     * query {
     * incident(id: "1") {
     * id
     * description
     * status
     * }
     * }
     * 
     * @param id Incident ID
     * @return Incident or null if not found
     */
    @QueryMapping
    public Incident incident(@Argument String id) {
        return dashboardService.getIncidentById(id);
    }

    /**
     * Get incidents for a specific governorate
     * 
     * GraphQL Query:
     * query {
     * incidentsByGovernorate(governorate: TUNIS) {
     * id
     * type
     * location { city }
     * }
     * }
     * 
     * @param governorate Tunisian governorate
     * @return List of incidents in that governorate
     */
    @QueryMapping
    public List<Incident> incidentsByGovernorate(@Argument String governorate) {
        return dashboardService.getIncidentsByGovernorate(governorate);
    }

    /**
     * Get only urgent incidents
     * 
     * GraphQL Query:
     * query {
     * urgentIncidents {
     * id
     * type
     * description
     * priority
     * }
     * }
     * 
     * @return List of urgent incidents
     */
    @QueryMapping
    public List<Incident> urgentIncidents() {
        return dashboardService.getUrgentIncidents();
    }

    /**
     * Get recent incidents within specified hours
     * 
     * GraphQL Query:
     * query {
     * recentIncidents(hours: 24) {
     * id
     * type
     * timestamps { createdAt }
     * }
     * }
     * 
     * @param hours Number of hours to look back (default: 24)
     * @return List of recent incidents
     */
    @QueryMapping
    public List<Incident> recentIncidents(@Argument Integer hours) {
        return dashboardService.getRecentIncidents(hours != null ? hours : 24);
    }

    /**
     * Get zoning information for a location
     * Fetches data from Service A (SOAP)
     * 
     * GraphQL Query:
     * query {
     * zoningInfo(locationId: "LOC-001") {
     * locationId
     * zoneType
     * floodRisk
     * }
     * }
     * 
     * @param locationId Location identifier
     * @return Zoning information or null if not found
     */
    @QueryMapping
    public ZoningInfo zoningInfo(@Argument String locationId) {
        return dashboardService.getZoningInfo(locationId);
    }

    /**
     * Get comprehensive dashboard statistics
     * 
     * GraphQL Query:
     * query {
     * dashboardStats {
     * totalIncidents
     * urgentIncidents
     * incidentsByStatus { status count }
     * incidentsByGovernorate { governorate count }
     * incidentsByType { type count }
     * recentIncidents { id type }
     * }
     * }
     * 
     * @return Dashboard statistics
     */
    @QueryMapping
    public DashboardStats dashboardStats() {
        return dashboardService.getDashboardStats();
    }
}
