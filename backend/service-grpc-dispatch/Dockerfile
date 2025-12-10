# Build Stage
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /build

# Copy Configuration
COPY pom.xml .
COPY cityguard-common/pom.xml ./cityguard-common/
COPY service-grpc-dispatch/pom.xml ./service-grpc-dispatch/
COPY service-soap-heritage/pom.xml ./service-soap-heritage/
COPY service-rest-reporting/pom.xml ./service-rest-reporting/
COPY service-graphql-dashboard/pom.xml ./service-graphql-dashboard/
COPY api-gateway/pom.xml ./api-gateway/
COPY orchestrator/pom.xml ./orchestrator/

# Copy Source
COPY cityguard-common/src ./cityguard-common/src
COPY service-grpc-dispatch/src ./service-grpc-dispatch/src

# Install Parent and Common
RUN mvn install -N -DskipTests
RUN mvn install -pl cityguard-common -DskipTests

# Build Service
# Ensure os-maven-plugin detects linux for the build container
RUN mvn package -pl service-grpc-dispatch -DskipTests

# Run Stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /build/service-grpc-dispatch/target/*.jar app.jar
EXPOSE 9094
ENTRYPOINT ["java", "-jar", "app.jar"]
