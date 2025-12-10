# Service C: GraphQL Dashboard - Step-by-Step Guide

## 🎯 What We're Building

**Service C** is a GraphQL API that provides a flexible dashboard interface. Unlike REST (Service B) where you get fixed responses, GraphQL lets clients request exactly the data they need in a single query.

### Why GraphQL?
- **Flexible**: Request only the fields you need
- **Efficient**: One request instead of multiple REST calls
- **Type-Safe**: Strong schema with auto-completion
- **Self-Documenting**: Built-in schema introspection

### Example
Instead of calling:
```
GET /api/incidents (gets ALL fields)
GET /api/zoning/LOC-001 (separate call)
```

With GraphQL, one query:
```graphql
query {
  incidents(limit: 5) {
    id
    type
    location { city }
  }
}
```

---

## 📋 Implementation Steps

### **STEP 1: Create Project Structure (POM)**

**What**: Create Maven configuration with GraphQL dependencies  
**Why**: Spring Boot needs specific libraries for GraphQL support  
**Time**: 5 minutes

**Explanation**:
- `spring-boot-starter-graphql`: Core GraphQL support
- `spring-boot-starter-web`: HTTP endpoint for GraphQL
- `spring-boot-starter-data-jpa`: Database access
- `postgresql`: Database driver

---

### **STEP 2: Configure Application**

**What**: Set up port, database, and GraphQL settings  
**Why**: Configure where service runs and how to access GraphiQL  
**Time**: 3 minutes

**Key Settings**:
- Port: 8083 (Services A=8081, B=8082, C=8083)
- GraphQL endpoint: `/graphql`
- GraphiQL UI: `/graphiql` (testing interface)

---

### **STEP 3: Main Application Class**

**What**: Create Spring Boot entry point  
**Why**: Standard Spring Boot application setup  
**Time**: 2 minutes

---

### **STEP 4: Define GraphQL Schema**

**What**: Create `schema.graphqls` file  
**Why**: This is the contract - defines what queries are available  
**Time**: 15 minutes

**Explanation**:
GraphQL uses a schema language to define:
- **Types**: Data structures (like Java classes)
- **Queries**: Read operations (like GET in REST)
- **Mutations**: Write operations (like POST/PUT in REST)

Example:
```graphql
type Incident {
  id: ID!           # ! means required
  type: String!
  description: String
}

type Query {
  incidents: [Incident!]!  # Returns array of incidents
}
```

---

### **STEP 5: Create Java Models**

**What**: Java POJOs matching GraphQL types  
**Why**: Spring GraphQL maps schema types to Java classes  
**Time**: 10 minutes

**Explanation**:
For each GraphQL type, we create a Java class:
- `Incident.java` → GraphQL `Incident` type
- `Location.java` → GraphQL `Location` type
- etc.

---

### **STEP 6: Create Query Resolver**

**What**: Java class with `@QueryMapping` methods  
**Why**: These methods handle GraphQL queries  
**Time**: 20 minutes

**Explanation**:
```java
@Controller
public class QueryResolver {
    
    @QueryMapping  // Maps to "incidents" query in schema
    public List<Incident> incidents() {
        // Fetch from database or Service B
        return incidentService.getAll();
    }
}
```

---

### **STEP 7: Create Mutation Resolver**

**What**: Handle create/update operations  
**Why**: Allow creating incidents via GraphQL  
**Time**: 10 minutes

---

### **STEP 8: Create Service Layer**

**What**: Business logic for data fetching  
**Why**: Separate concerns - resolvers call services  
**Time**: 15 minutes

---

### **STEP 9: Integrate Services A & B**

**What**: Call SOAP (Service A) and REST (Service B)  
**Why**: GraphQL aggregates data from multiple sources  
**Time**: 20 minutes

**Explanation**:
Service C doesn't store data - it fetches from:
- Service A (SOAP): Zoning information
- Service B (REST): Incidents
- Then combines them in responses

---

### **STEP 10: Test with GraphiQL**

**What**: Use built-in testing interface  
**Why**: GraphiQL provides auto-completion and docs  
**Time**: 10 minutes

**How to Access**:
1. Start service: `mvn spring-boot:run`
2. Open browser: `http://localhost:8083/graphiql`
3. Write queries with auto-completion!

---

### **STEP 11: Create Sample Queries**

**What**: Document common query patterns  
**Why**: Help users understand how to use the API  
**Time**: 10 minutes

---

### **STEP 12: Documentation**

**What**: Create API documentation  
**Why**: Explain available queries and usage  
**Time**: 10 minutes

---

## 🎓 GraphQL Concepts Explained

### 1. Schema-First Development
- Define schema FIRST (like WSDL for SOAP)
- Then implement resolvers
- Schema is the contract

### 2. Types
```graphql
type Incident {
  id: ID!           # Built-in ID type
  type: String!     # Required string
  priority: String  # Optional string
}
```

### 3. Queries (Read)
```graphql
type Query {
  # Get all incidents
  incidents: [Incident!]!
  
  # Get one incident
  incident(id: ID!): Incident
  
  # With filters
  incidentsByCity(city: String!): [Incident!]!
}
```

### 4. Mutations (Write)
```graphql
type Mutation {
  createIncident(input: IncidentInput!): Incident!
}

input IncidentInput {
  type: String!
  description: String!
}
```

### 5. Resolvers (Java Implementation)
```java
@Controller
public class QueryResolver {
    
    @QueryMapping
    public List<Incident> incidents() {
        return service.findAll();
    }
    
    @QueryMapping
    public Incident incident(@Argument String id) {
        return service.findById(id);
    }
}
```

---

## 📊 Architecture Diagram

```
┌─────────────────────────────────────────┐
│         GraphQL Service (Port 8083)     │
│                                         │
│  ┌─────────────────────────────────┐  │
│  │  GraphQL Schema (schema.graphqls)│  │
│  └─────────────────────────────────┘  │
│              ↓                          │
│  ┌─────────────────────────────────┐  │
│  │    Query/Mutation Resolvers     │  │
│  └─────────────────────────────────┘  │
│              ↓                          │
│  ┌─────────────────────────────────┐  │
│  │       Service Layer             │  │
│  └─────────────────────────────────┘  │
│         ↓              ↓                │
└─────────┼──────────────┼────────────────┘
          ↓              ↓
    ┌─────────┐    ┌──────────┐
    │Service A│    │Service B │
    │  SOAP   │    │   REST   │
    │ (8081)  │    │  (8082)  │
    └─────────┘    └──────────┘
          ↓              ↓
    ┌──────────────────────────┐
    │   PostgreSQL (5433)      │
    └──────────────────────────┘
```

---

## 🚀 Ready to Start?

We'll now implement each step with full code and explanations.

**Total Estimated Time**: 2-3 hours

Let's begin with Step 1!
