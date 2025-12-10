package com.cityguard.graphql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Service C: Dashboard (GraphQL)
 * 
 * This microservice provides a GraphQL API for flexible dashboard queries.
 * It aggregates data from Services A (SOAP) and B (REST) to provide a unified
 * interface for the CityGuard emergency response system.
 * 
 * <p>
 * Key Features:
 * </p>
 * <ul>
 * <li>GraphQL API with flexible queries</li>
 * <li>Data aggregation from multiple services</li>
 * <li>Built-in GraphiQL testing interface</li>
 * <li>Tunisian context support</li>
 * <li>Real-time statistics and analytics</li>
 * </ul>
 * 
 * <p>
 * Architecture:
 * </p>
 * <ul>
 * <li>Port: 8083</li>
 * <li>GraphQL Endpoint: /graphql</li>
 * <li>GraphiQL UI: /graphiql</li>
 * <li>Database: PostgreSQL (port 5433, shared)</li>
 * </ul>
 * 
 * <p>
 * GraphQL Advantages:
 * </p>
 * <ul>
 * <li>Request only needed fields (no over-fetching)</li>
 * <li>Single query for multiple resources</li>
 * <li>Strong typing with schema</li>
 * <li>Self-documenting API</li>
 * </ul>
 * 
 * @author CityGuard Team
 * @version 1.0.0
 * @since 2025-12-10
 */
@SpringBootApplication
public class DashboardServiceApplication {

    /**
     * Main entry point for the Dashboard Service application.
     * 
     * Initializes the Spring Boot context and starts the embedded Tomcat server.
     * The GraphQL endpoint will be available on port 8083.
     * 
     * Access GraphiQL at: http://localhost:8083/graphiql
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        SpringApplication.run(DashboardServiceApplication.class, args);
    }
}
