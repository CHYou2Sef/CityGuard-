package com.cityguard.graphql.model;

import lombok.Data;

/**
 * Input model for creating incidents
 * Maps to the IncidentInput input type in schema.graphqls
 */
@Data
public class IncidentInput {
    private String type;
    private String description;
    private Double latitude;
    private Double longitude;
    private String address;
    private String governorate;
    private String city;
    private String district;
    private String reporterName;
    private String reporterPhone;
    private String reporterEmail;
}
