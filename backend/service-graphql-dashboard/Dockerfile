# Build Stage
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /build

# Copy Configuration
COPY pom.xml .
COPY cityguard-common/pom.xml ./cityguard-common/
COPY service-graphql-dashboard/pom.xml ./service-graphql-dashboard/
COPY service-soap-heritage/pom.xml ./service-soap-heritage/
COPY service-rest-reporting/pom.xml ./service-rest-reporting/
COPY service-grpc-dispatch/pom.xml ./service-grpc-dispatch/
COPY api-gateway/pom.xml ./api-gateway/
COPY orchestrator/pom.xml ./orchestrator/

# Copy Source
COPY cityguard-common/src ./cityguard-common/src
COPY service-graphql-dashboard/src ./service-graphql-dashboard/src

# Install Parent and Common
RUN mvn install -N -DskipTests
RUN mvn install -pl cityguard-common -DskipTests

# Build Service
RUN mvn package -pl service-graphql-dashboard -DskipTests

# Run Stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /build/service-graphql-dashboard/target/*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "app.jar"]
