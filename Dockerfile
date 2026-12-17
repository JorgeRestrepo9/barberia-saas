# syntax=docker/dockerfile:1

FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace

COPY backend/pom.xml ./
RUN mvn -B dependency:go-offline

COPY backend/src ./src
RUN mvn -B clean package -DskipTests

FROM eclipse-temurin:21-jre-alpine AS runtime
RUN addgroup -S barberia && adduser -S barberia -G barberia
WORKDIR /app

COPY --from=build /workspace/target/*.jar app.jar
USER barberia

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
