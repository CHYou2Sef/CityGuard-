package com.cityguard.rest.controller;

import com.cityguard.rest.dto.*;
import com.cityguard.rest.model.*;
import com.cityguard.rest.service.IncidentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // For future frontend integration
public class IncidentController {

    private final IncidentService incidentService;

    /**
     * Create a new incident
     * POST /api/incidents
     */
    @PostMapping
    public ResponseEntity<IncidentResponse> createIncident(@Valid @RequestBody IncidentRequest request) {
        IncidentResponse response = incidentService.createIncident(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Get incident by ID
     * GET /api/incidents/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<IncidentResponse> getIncidentById(@PathVariable Long id) {
        IncidentResponse response = incidentService.getIncidentById(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Get all incidents with optional filters and pagination
     * GET
     * /api/incidents?type=POTHOLE&status=REPORTED&governorate=TUNIS&page=0&size=20
     */
    @GetMapping
    public ResponseEntity<Page<IncidentResponse>> getAllIncidents(
            @RequestParam(required = false) IncidentType type,
            @RequestParam(required = false) IncidentStatus status,
            @RequestParam(required = false) Governorate governorate,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) Priority priority,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {

        Page<IncidentResponse> incidents = incidentService.getAllIncidents(
                type, status, governorate, city, priority, pageable);
        return ResponseEntity.ok(incidents);
    }

    /**
     * Update incident status
     * PUT /api/incidents/{id}/status
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<IncidentResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody StatusUpdateRequest request) {
        IncidentResponse response = incidentService.updateStatus(id, request);
        return ResponseEntity.ok(response);
    }

    /**
     * Delete incident
     * DELETE /api/incidents/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIncident(@PathVariable Long id) {
        incidentService.deleteIncident(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get statistics
     * GET /api/incidents/stats
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        Map<String, Object> stats = incidentService.getStatistics();
        return ResponseEntity.ok(stats);
    }
}
