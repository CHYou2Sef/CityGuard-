package com.cityguard.graphql.model;

import lombok.Data;
import java.util.List;

/**
 * Dashboard statistics model
 * Aggregates data from multiple sources
 * Maps to the DashboardStats type in schema.graphqls
 */
@Data
public class DashboardStats {
    private Integer totalIncidents;
    private Integer urgentIncidents;
    private List<StatusCount> incidentsByStatus;
    private List<GovernorateCount> incidentsByGovernorate;
    private List<TypeCount> incidentsByType;
    private List<Incident> recentIncidents;
}
