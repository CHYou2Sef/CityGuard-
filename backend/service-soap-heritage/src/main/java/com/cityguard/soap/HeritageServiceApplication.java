package com.cityguard.soap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Service A: Heritage and Zoning Information (SOAP)
 * 
 * This microservice provides SOAP-based access to heritage building and zoning
 * data
 * for the CityGuard emergency response system. It follows a contract-first
 * approach
 * where the WSDL is generated from the XSD schema (zoning.xsd).
 * 
 * <p>
 * Key Features:
 * </p>
 * <ul>
 * <li>Contract-First SOAP service (XSD → JAXB → Java)</li>
 * <li>WSDL available at: http://localhost:8081/ws/zoning.wsdl</li>
 * <li>PostgreSQL database integration via JPA</li>
 * <li>Tunisian location data support</li>
 * </ul>
 * 
 * <p>
 * Architecture:
 * </p>
 * <ul>
 * <li>Port: 8081</li>
 * <li>Database: PostgreSQL (port 5433)</li>
 * <li>SOAP Endpoint: /ws</li>
 * </ul>
 * 
 * @author CityGuard Team
 * @version 1.0.0
 * @since 2025-12-10
 */
@SpringBootApplication
public class HeritageServiceApplication {

    /**
     * Main entry point for the Heritage Service application.
     * 
     * Initializes the Spring Boot context and starts the embedded Tomcat server.
     * The service will be available on port 8081 as configured in
     * application.properties.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        SpringApplication.run(HeritageServiceApplication.class, args);
    }

}
