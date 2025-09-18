# Use an official OpenJDK runtime as base image
FROM openjdk:17-jdk-slim

# Set working directory inside container
WORKDIR /app

# Copy the jar file into container
COPY target/EmailService-0.0.1-SNAPSHOT.jar app.jar

# Expose the port (must match server.port in application.properties)
EXPOSE 8060

# Command to run the jar
ENTRYPOINT ["java", "-jar", "app.jar"]
