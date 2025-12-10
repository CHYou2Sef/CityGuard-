package com.cityguard.soap.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "zoning_info")
@Data
public class ZoningEntity {

    @Id
    private String locationId;

    private String zoneType;
    private int constructionYear;
    private boolean flammableDbRisk;
    private boolean floodRisk;
}
