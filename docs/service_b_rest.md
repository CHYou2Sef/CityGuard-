# Service B: Citizen Reporting (REST)

## 1. Role (Rôle)
This service is the primary entry point for citizens to interact with the system. It manages the lifecycle of an incident report.

## 2. Goal (Objectif)
To allow citizens to easily and quickly report urban incidents (potholes, fires, accidents) via mobile or web applications using standard HTTP methods.

## 3. Functionality (Fonctionnalités)
- **Create Incident**: `POST /api/incidents`
- **View Incident**: `GET /api/incidents/{id}`
- **List Incidents**: `GET /api/incidents` (with filters)
- **Update Status**: `PUT /api/incidents/{id}/status` (For admin/system use)

## 4. Structure & Architecture
- **Type**: RESTful API.
- **Technology**: Spring Web MVC (`spring-boot-starter-web`).
- **Data Persistence**: PostgreSQL (via Spring Data JPA).
- **Communication Style**: Synchronous HTTP calls.

## 5. File Settings & Configuration

### `pom.xml` Dependencies
```xml
<dependencies>
    <!-- Web (REST) -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <!-- Database Access -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <!-- PostgreSQL Driver -->
    <dependency>
        <groupId>org.postgresql</groupId>
        <artifactId>postgresql</artifactId>
        <scope>runtime</scope>
    </dependency>
</dependencies>
```

### Key Files
1.  **`IncidentController.java`**: Defines the `@RestController` endpoints.
2.  **`Incident.java`**: The `@Entity` representing the database table. Fields: `id`, `type`, `description`, `lat`, `lon`, `status`.
3.  **`IncidentRepository.java`**: Interface extending `JpaRepository` for database operations.
4.  **`application.properties`**:
    ```properties
    spring.datasource.url=jdbc:postgresql://postgres:5432/cityguard
    spring.jpa.hibernate.ddl-auto=update
    ```
