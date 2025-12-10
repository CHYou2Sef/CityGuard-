package com.cityguard.rest.dto;

import com.cityguard.rest.model.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class IncidentRequest {

    @NotNull(message = "Incident type is required")
    private IncidentType type;

    @NotBlank(message = "Description is required")
    @Size(min = 10, max = 1000, message = "Description must be between 10 and 1000 characters")
    private String description;

    @NotNull(message = "Latitude is required")
    @DecimalMin(value = "30.0", message = "Latitude must be valid for Tunisia")
    @DecimalMax(value = "38.0", message = "Latitude must be valid for Tunisia")
    private Double latitude;

    @NotNull(message = "Longitude is required")
    @DecimalMin(value = "7.0", message = "Longitude must be valid for Tunisia")
    @DecimalMax(value = "12.0", message = "Longitude must be valid for Tunisia")
    private Double longitude;

    @Size(max = 200, message = "Address must not exceed 200 characters")
    private String address;

    private Governorate governorate;

    @Size(max = 100, message = "City name must not exceed 100 characters")
    private String city;

    @Size(max = 100, message = "District name must not exceed 100 characters")
    private String district;

    @Size(max = 100, message = "Reporter name must not exceed 100 characters")
    private String reporterName;

    @Pattern(regexp = "^\\+216\\s?\\d{2}\\s?\\d{3}\\s?\\d{3}$", message = "Phone number must be in Tunisian format: +216 XX XXX XXX")
    private String reporterPhone;

    @Email(message = "Email must be valid")
    private String reporterEmail;
}
