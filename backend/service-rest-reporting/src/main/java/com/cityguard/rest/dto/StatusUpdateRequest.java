package com.cityguard.rest.dto;

import com.cityguard.rest.model.IncidentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StatusUpdateRequest {

    @NotNull(message = "Status is required")
    private IncidentStatus status;

    private String notes;
}
