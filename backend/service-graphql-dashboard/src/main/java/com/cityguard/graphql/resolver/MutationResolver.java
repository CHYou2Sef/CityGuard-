package com.cityguard.graphql.resolver;

import com.cityguard.graphql.model.Incident;
import com.cityguard.graphql.model.IncidentInput;
import com.cityguard.graphql.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

/**
 * GraphQL Mutation Resolver
 * 
 * This class handles all GraphQL mutations (write operations).
 * Mutations are used to create, update, or delete data.
 * 
 * How it works:
 * 1. @MutationMapping annotation maps method to GraphQL mutation
 * 2. Method name must match mutation name in schema
 * 3. @Argument annotation maps GraphQL arguments to method parameters
 * 4. Return type must match GraphQL schema type
 * 
 * Example:
 * GraphQL Mutation:
 * mutation {
 * createIncident(input: {...}) {
 * id
 * type
 * }
 * }
 */
@Controller
@RequiredArgsConstructor
public class MutationResolver {

    private final DashboardService dashboardService;

    /**
     * Create a new incident
     * Delegates to Service B (REST API)
     * 
     * GraphQL Mutation:
     * mutation {
     * createIncident(input: {
     * type: POTHOLE
     * description: "Large pothole on main road"
     * latitude: 36.8065
     * longitude: 10.1815
     * city: "Tunis"
     * governorate: TUNIS
     * reporterPhone: "+216 20 123 456"
     * }) {
     * id
     * type
     * status
     * priority
     * }
     * }
     * 
     * @param input Incident data (type, description, location, reporter)
     * @return Created incident with generated ID and calculated priority
     */
    @MutationMapping
    public Incident createIncident(@Argument("input") IncidentInput input) {
        return dashboardService.createIncident(input);
    }

    /**
     * Update incident status
     * 
     * GraphQL Mutation:
     * mutation {
     * updateIncidentStatus(id: "1", status: IN_PROGRESS) {
     * id
     * status
     * timestamps { updatedAt }
     * }
     * }
     * 
     * @param id     Incident ID
     * @param status New status (REPORTED, IN_PROGRESS, RESOLVED, CLOSED, REJECTED)
     * @return Updated incident
     */
    @MutationMapping
    public Incident updateIncidentStatus(@Argument("id") String id, @Argument("status") String status) {
        return dashboardService.updateIncidentStatus(id, status);
    }
}
