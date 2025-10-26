# Use a Java 17 base image
FROM eclipse-temurin:17-jdk-alpine

# Set workdir
WORKDIR /app

# Copy built jar into container
COPY target/*.jar app.jar

# Expose port (match your service)
EXPOSE 8081

# Run the jar
ENTRYPOINT ["java", "-jar", "app.jar"]
