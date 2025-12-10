package com.cityguard.graphql.model;

import lombok.Data;

/**
 * Zoning information model
 * Data fetched from Service A (SOAP)
 * Maps to the ZoningInfo type in schema.graphqls
 */
@Data
public class ZoningInfo {
    private String locationId;
    private String zoneType;
    private Integer constructionYear;
    private Boolean flammableDbRisk;
    private Boolean floodRisk;
    private String riskLevel;
}
