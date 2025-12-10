# Service C: Citizen Dashboard (GraphQL)

## 1. Role (Rôle)
This service aggregates data to provide a personalized, efficient view for the citizen's mobile or web dashboard.

## 2. Goal (Objectif)
To resolve the "Under-fetching" and "Over-fetching" problems common in REST. It allows the frontend to request a precise aggregated view (User Profile + Gamification Score + My Requests) in a single query.
Example: *Get my username, my total points, and the list of my last 5 reports with their status.*

## 3. Functionality (Fonctionnalités)
- **User Profile**: `Query { user(id: ID) { ... } }`
- **My Incidents**: `Query { myIncidents { ... } }` (Fetched/Proxied from Service B)
- **Gamification**: `Query { leaderboard { ... } }`

## 4. Structure & Architecture
- **Type**: GraphQL API.
- **Technology**: Spring for GraphQL (`spring-boot-starter-graphql`).
- **Communication Style**: Flexible Query Language.

## 5. File Settings & Configuration

### `pom.xml` Dependencies
```xml
<dependencies>
    <!-- GraphQL Support -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-graphql</artifactId>
    </dependency>
    <!-- Web (to expose /graphql endpoint) -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
</dependencies>
```

### Key Files
1.  **`schema.graphqls`** (in `src/main/resources/graphql/`): Defines the types and queries.
    ```graphql
    type Query {
        user(id: ID): User
        myIncidents: [Incident]
    }
    type User {
        id: ID
        username: String
        points: Int
    }
    ```
2.  **`UserController.java`**: annotated with `@Controller`. Use `@QueryMapping` to fetch data.
