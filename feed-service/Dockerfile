# Use a Java 17 base image
FROM eclipse-temurin:17-jdk-alpine


ENV MAVEN_VERSION=3.9.4
ENV MAVEN_HOME=/usr/share/maven
ENV PATH=${MAVEN_HOME}/bin:${PATH}

# Install required tools
RUN apk add --no-cache curl tar bash

# Download and extract Maven
RUN curl -fsSL https://archive.apache.org/dist/maven/maven-3/${MAVEN_VERSION}/binaries/apache-maven-${MAVEN_VERSION}-bin.tar.gz \
    | tar -xz -C /usr/share \
    && mv /usr/share/apache-maven-${MAVEN_VERSION} /usr/share/maven \

# Set workdir
WORKDIR /app

# Copy built jar into container
COPY target/*.jar app.jar

# Expose port (match your service)
EXPOSE 8080

# Run the jar
ENTRYPOINT ["java", "-jar", "app.jar"]
