# Build Stage
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /build

# Copy Configuration
COPY pom.xml .
COPY cityguard-common/pom.xml ./cityguard-common/
COPY service-soap-heritage/pom.xml ./service-soap-heritage/
COPY service-rest-reporting/pom.xml ./service-rest-reporting/
COPY service-graphql-dashboard/pom.xml ./service-graphql-dashboard/
COPY service-grpc-dispatch/pom.xml ./service-grpc-dispatch/
COPY api-gateway/pom.xml ./api-gateway/
COPY orchestrator/pom.xml ./orchestrator/

# Pre-fetch dependencies (for caching)
# RUN mvn dependency:go-offline -B -pl service-soap-heritage -am

# Copy Source
COPY cityguard-common/src ./cityguard-common/src
COPY service-soap-heritage/src ./service-soap-heritage/src
COPY service-soap-heritage/src/main/resources/zoning.xsd ./service-soap-heritage/src/main/resources/

# Install Parent and Common
RUN mvn install -N -DskipTests
RUN mvn install -pl cityguard-common -DskipTests

# Build Service
RUN mvn package -pl service-soap-heritage -DskipTests

# Run Stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /build/service-soap-heritage/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
