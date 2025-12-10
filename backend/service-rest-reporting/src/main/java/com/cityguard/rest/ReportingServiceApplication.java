package com.cityguard.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Service B: Citizen Incident Reporting (REST)
 * 
 * This microservice provides a RESTful API for citizens to report and track
 * urban incidents across Tunisia. It supports CRUD operations with advanced
 * filtering, pagination, and statistics.
 * 
 * <p>
 * Key Features:
 * </p>
 * <ul>
 * <li>RESTful API with 6 endpoints</li>
 * <li>Tunisian context (24 governorates, real coordinates)</li>
 * <li>Phone number validation (+216 format)</li>
 * <li>Advanced filtering and pagination</li>
 * <li>Real-time statistics</li>
 * </ul>
 * 
 * <p>
 * Architecture:
 * </p>
 * <ul>
 * <li>Port: 8082</li>
 * <li>Database: PostgreSQL (port 5433, shared with Service A)</li>
 * <li>Base Path: /api/incidents</li>
 * </ul>
 * 
 * <p>
 * Endpoints:
 * </p>
 * <ul>
 * <li>POST /api/incidents - Create incident</li>
 * <li>GET /api/incidents - List with filters</li>
 * <li>GET /api/incidents/{id} - Get by ID</li>
 * <li>PUT /api/incidents/{id}/status - Update status</li>
 * <li>DELETE /api/incidents/{id} - Delete</li>
 * <li>GET /api/incidents/stats - Statistics</li>
 * </ul>
 * 
 * @author CityGuard Team
 * @version 1.0.0
 * @since 2025-12-10
 */
@SpringBootApplication
public class ReportingServiceApplication {

    /**
     * Main entry point for the Reporting Service application.
     * 
     * Initializes the Spring Boot context and starts the embedded Tomcat server.
     * The service will be available on port 8082 as configured in
     * application.properties.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        SpringApplication.run(ReportingServiceApplication.class, args);
    }
}
