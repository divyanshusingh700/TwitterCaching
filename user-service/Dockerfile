FROM maven:3.9.11 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests -pl user-service -am
ENV MAVEN_VERSION=3.9.4
ENV MAVEN_HOME=/usr/share/maven
ENV PATH=${MAVEN_HOME}/bin:${PATH}

# Install required tools
RUN apk add --no-cache curl tar bash

# Download and extract Maven
RUN curl -fsSL https://archive.apache.org/dist/maven/maven-3/${MAVEN_VERSION}/binaries/apache-maven-${MAVEN_VERSION}-bin.tar.gz \
    | tar -xz -C /usr/share \
    && mv /usr/share/apache-maven-${MAVEN_VERSION} /usr/share/maven
FROM eclipse-temurin:17-jdk-alpine


# Set workdir
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

# Expose port (match your service)
EXPOSE 8082

# Run the jar
ENTRYPOINT ["java", "-jar", "app.jar"]
