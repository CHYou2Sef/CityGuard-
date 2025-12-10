package com.cityguard.graphql.model;

import lombok.Data;

/**
 * Timestamps model for incident lifecycle
 * Maps to the Timestamps type in schema.graphqls
 */
@Data
public class Timestamps {
    private String createdAt;
    private String updatedAt;
    private String resolvedAt;
}
