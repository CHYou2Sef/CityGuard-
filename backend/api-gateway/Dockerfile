# Build Stage
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /build

# Copy Configuration
COPY pom.xml .
COPY cityguard-common/pom.xml ./cityguard-common/
COPY api-gateway/pom.xml ./api-gateway/
COPY service-soap-heritage/pom.xml ./service-soap-heritage/
COPY service-rest-reporting/pom.xml ./service-rest-reporting/
COPY service-graphql-dashboard/pom.xml ./service-graphql-dashboard/
COPY service-grpc-dispatch/pom.xml ./service-grpc-dispatch/
COPY orchestrator/pom.xml ./orchestrator/

# Copy Source
COPY cityguard-common/src ./cityguard-common/src
COPY api-gateway/src ./api-gateway/src

# Install Parent and Common
RUN mvn install -N -DskipTests
RUN mvn install -pl cityguard-common -DskipTests

# Build Service
RUN mvn package -pl api-gateway -DskipTests

# Run Stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /build/api-gateway/target/*.jar app.jar
EXPOSE 8888
ENTRYPOINT ["java", "-jar", "app.jar"]
