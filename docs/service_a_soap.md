# Service A: Heritage and Zoning (SOAP)

## 1. Role (Rôle)
This service acts as the strict, regulatory source of truth for location data. It represents the interface with "legacy" or governmental systems (Cadastre, Urban Planning).

## 2. Goal (Objectif)
To provide static, reliable technical data about a specific geographical location. It answers questions like:
- "Is this building a historical monument?"
- "Is this zone prone to flooding?"
- "Are there hazardous materials stored here?"

## 3. Functionality (Fonctionnalités)
- **GetZoningInfo**: Receives coordinates (lat/lon) or an address ID and returns a strictly formatted XML response containing zoning details.

## 4. Structure & Architecture
- **Type**: SOAP Web Service (Contract First).
- **Technology**: Spring Web Services (`spring-boot-starter-web-services`).
- **Data Format**: XML (marshaled/unmarshaled via JAXB).
- **Communication Style**: Synchronous, Request/Response.

## 5. File Settings & Configuration

### `pom.xml` Dependencies
```xml
<dependencies>
    <!-- Core Spring Web Services -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web-services</artifactId>
    </dependency>
    <!-- WSDL Generation -->
    <dependency>
        <groupId>wsdl4j</groupId>
        <artifactId>wsdl4j</artifactId>
    </dependency>
    <!-- JAXB for XML Binding -->
    <dependency>
        <groupId>org.glassfish.jaxb</groupId>
        <artifactId>jaxb-runtime</artifactId>
    </dependency>
</dependencies>
```

### Key Files
1.  **`src/main/resources/zoning.xsd`**: The XML Schema Definition defining the request and response structure. **(Crucial: This is the contract)**.
2.  **`ZoningEndpoint.java`**: The `@Endpoint` class that handles incoming XML requests and delegates triggers logic.
3.  **`WebServiceConfig.java`**: Configuration class with `@EnableWs` to expose the WSDL (e.g., at `/ws/zoning.wsdl`).

### Example XSD Snippet
```xml
<xs:element name="getZoningRequest">
    <xs:complexType>
        <xs:sequence>
            <xs:element name="locationId" type="xs:string"/>
        </xs:sequence>
    </xs:complexType>
</xs:element>
```
