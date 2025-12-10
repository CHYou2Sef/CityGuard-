package com.cityguard.graphql.model;

import lombok.Data;

/**
 * Incident model for GraphQL responses
 * Maps to the Incident type in schema.graphqls
 */
@Data
public class Incident {
    private String id;
    private String type;
    private String description;
    private Location location;
    private String status;
    private String priority;
    private Reporter reporter;
    private Timestamps timestamps;
}
