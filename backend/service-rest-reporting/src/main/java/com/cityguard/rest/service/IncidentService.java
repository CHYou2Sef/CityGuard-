package com.cityguard.rest.service;

import com.cityguard.rest.dto.*;
import com.cityguard.rest.exception.IncidentNotFoundException;
import com.cityguard.rest.model.*;
import com.cityguard.rest.repository.IncidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class IncidentService {

    private final IncidentRepository incidentRepository;

    @Transactional
    public IncidentResponse createIncident(IncidentRequest request) {
        Incident incident = mapToEntity(request);
        Incident saved = incidentRepository.save(incident);
        return mapToResponse(saved);
    }

    public IncidentResponse getIncidentById(Long id) {
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new IncidentNotFoundException(id));
        return mapToResponse(incident);
    }

    public Page<IncidentResponse> getAllIncidents(
            IncidentType type,
            IncidentStatus status,
            Governorate governorate,
            String city,
            Priority priority,
            Pageable pageable) {

        Page<Incident> incidents;

        // Apply filters
        if (governorate != null && status != null) {
            incidents = incidentRepository.findByGovernorateAndStatus(governorate, status, pageable);
        } else if (city != null && status != null) {
            incidents = incidentRepository.findByCityAndStatus(city, status, pageable);
        } else if (governorate != null) {
            incidents = incidentRepository.findByGovernorate(governorate, pageable);
        } else if (city != null) {
            incidents = incidentRepository.findByCity(city, pageable);
        } else if (status != null) {
            incidents = incidentRepository.findByStatus(status, pageable);
        } else if (type != null) {
            incidents = incidentRepository.findByType(type, pageable);
        } else if (priority != null) {
            incidents = incidentRepository.findByPriority(priority, pageable);
        } else {
            incidents = incidentRepository.findAll(pageable);
        }

        return incidents.map(this::mapToResponse);
    }

    @Transactional
    public IncidentResponse updateStatus(Long id, StatusUpdateRequest request) {
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new IncidentNotFoundException(id));

        incident.setStatus(request.getStatus());

        // Set resolved timestamp if status is RESOLVED or CLOSED
        if (request.getStatus() == IncidentStatus.RESOLVED ||
                request.getStatus() == IncidentStatus.CLOSED) {
            incident.setResolvedAt(LocalDateTime.now());
        }

        Incident updated = incidentRepository.save(incident);
        return mapToResponse(updated);
    }

    @Transactional
    public void deleteIncident(Long id) {
        if (!incidentRepository.existsById(id)) {
            throw new IncidentNotFoundException(id);
        }
        incidentRepository.deleteById(id);
    }

    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();

        // Count by status
        Map<String, Long> statusCounts = new HashMap<>();
        incidentRepository.countByStatusGrouped().forEach(result -> {
            statusCounts.put(result[0].toString(), (Long) result[1]);
        });
        stats.put("byStatus", statusCounts);

        // Count by governorate
        Map<String, Long> governorateCounts = new HashMap<>();
        incidentRepository.countByGovernorateGrouped().forEach(result -> {
            if (result[0] != null) {
                governorateCounts.put(result[0].toString(), (Long) result[1]);
            }
        });
        stats.put("byGovernorate", governorateCounts);

        // Count by type
        Map<String, Long> typeCounts = new HashMap<>();
        incidentRepository.countByTypeGrouped().forEach(result -> {
            typeCounts.put(result[0].toString(), (Long) result[1]);
        });
        stats.put("byType", typeCounts);

        // Total count
        stats.put("total", incidentRepository.count());

        return stats;
    }

    // Mapping methods
    private Incident mapToEntity(IncidentRequest request) {
        Incident incident = new Incident();
        incident.setType(request.getType());
        incident.setDescription(request.getDescription());
        incident.setLatitude(request.getLatitude());
        incident.setLongitude(request.getLongitude());
        incident.setAddress(request.getAddress());
        incident.setGovernorate(request.getGovernorate());
        incident.setCity(request.getCity());
        incident.setDistrict(request.getDistrict());
        incident.setReporterName(request.getReporterName());
        incident.setReporterPhone(request.getReporterPhone());
        incident.setReporterEmail(request.getReporterEmail());
        return incident;
    }

    private IncidentResponse mapToResponse(Incident incident) {
        IncidentResponse response = new IncidentResponse();
        response.setId(incident.getId());
        response.setType(incident.getType());
        response.setDescription(incident.getDescription());
        response.setLatitude(incident.getLatitude());
        response.setLongitude(incident.getLongitude());
        response.setAddress(incident.getAddress());
        response.setGovernorate(incident.getGovernorate());
        response.setCity(incident.getCity());
        response.setDistrict(incident.getDistrict());
        response.setStatus(incident.getStatus());
        response.setReporterName(incident.getReporterName());
        response.setReporterPhone(incident.getReporterPhone());
        response.setReporterEmail(incident.getReporterEmail());
        response.setPriority(incident.getPriority());
        response.setCreatedAt(incident.getCreatedAt());
        response.setUpdatedAt(incident.getUpdatedAt());
        response.setResolvedAt(incident.getResolvedAt());
        response.setFullAddress(incident.getFullAddress());
        return response;
    }
}
