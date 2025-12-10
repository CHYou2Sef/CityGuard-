package com.cityguard.rest.dto;

import com.cityguard.rest.model.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class IncidentResponse {

    private Long id;
    private IncidentType type;
    private String description;
    private Double latitude;
    private Double longitude;
    private String address;
    private Governorate governorate;
    private String city;
    private String district;
    private IncidentStatus status;
    private String reporterName;
    private String reporterPhone;
    private String reporterEmail;
    private Priority priority;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime resolvedAt;
    private String fullAddress;
}
