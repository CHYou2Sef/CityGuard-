package com.cityguard.graphql.model;

import lombok.Data;

/**
 * Location model with Tunisian context
 * Maps to the Location type in schema.graphqls
 */
@Data
public class Location {
    private Double latitude;
    private Double longitude;
    private String address;
    private String governorate;
    private String city;
    private String district;
    private String fullAddress;
}
