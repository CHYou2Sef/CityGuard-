package com.cityguard.rest.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "incidents")
@Data
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Incident details
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "Incident type is required")
    private IncidentType type;

    @Column(nullable = false, length = 1000)
    @NotBlank(message = "Description is required")
    @Size(min = 10, max = 1000, message = "Description must be between 10 and 1000 characters")
    private String description;

    // Tunisian location data
    @Column(nullable = false)
    @NotNull(message = "Latitude is required")
    @DecimalMin(value = "30.0", message = "Latitude must be valid for Tunisia")
    @DecimalMax(value = "38.0", message = "Latitude must be valid for Tunisia")
    private Double latitude;

    @Column(nullable = false)
    @NotNull(message = "Longitude is required")
    @DecimalMin(value = "7.0", message = "Longitude must be valid for Tunisia")
    @DecimalMax(value = "12.0", message = "Longitude must be valid for Tunisia")
    private Double longitude;

    @Column(length = 200)
    @Size(max = 200, message = "Address must not exceed 200 characters")
    private String address;

    @Enumerated(EnumType.STRING)
    private Governorate governorate;

    @Column(length = 100)
    @Size(max = 100, message = "City name must not exceed 100 characters")
    private String city;

    @Column(length = 100)
    @Size(max = 100, message = "District name must not exceed 100 characters")
    private String district;

    // Status tracking
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IncidentStatus status = IncidentStatus.REPORTED;

    // Reporter information (Tunisian format)
    @Column(length = 100)
    @Size(max = 100, message = "Reporter name must not exceed 100 characters")
    private String reporterName;

    @Pattern(regexp = "^\\+216\\s?\\d{2}\\s?\\d{3}\\s?\\d{3}$", message = "Phone number must be in Tunisian format: +216 XX XXX XXX")
    @Column(length = 20)
    private String reporterPhone;

    @Email(message = "Email must be valid")
    @Column(length = 100)
    private String reporterEmail;

    // Priority (based on Tunisian municipal priorities)
    @Enumerated(EnumType.STRING)
    private Priority priority = Priority.MEDIUM;

    // Timestamps
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Column
    private LocalDateTime resolvedAt;

    // Helper methods
    @PrePersist
    public void prePersist() {
        if (priority == null) {
            priority = calculatePriority();
        }
        if (status == null) {
            status = IncidentStatus.REPORTED;
        }
    }

    public Priority calculatePriority() {
        return switch (type) {
            case FIRE, ACCIDENT, WATER_LEAK -> Priority.URGENT;
            case FLOOD, SEWAGE_ISSUE, ILLEGAL_DUMPING -> Priority.HIGH;
            case POTHOLE, STREET_LIGHTING, GARBAGE_COLLECTION -> Priority.MEDIUM;
            default -> Priority.LOW;
        };
    }

    public String getFullAddress() {
        StringBuilder fullAddress = new StringBuilder();
        if (address != null && !address.isBlank()) {
            fullAddress.append(address);
        }
        if (city != null && !city.isBlank()) {
            if (fullAddress.length() > 0)
                fullAddress.append(", ");
            fullAddress.append(city);
        }
        if (governorate != null) {
            if (fullAddress.length() > 0)
                fullAddress.append(", ");
            fullAddress.append("Governorate of ").append(governorate);
        }
        return fullAddress.toString();
    }
}
