# Dockerfile for SisMan-DP Backend
# Demonstrating Cloud Computing Skills: Containerization
FROM openjdk:17-jdk-slim

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
