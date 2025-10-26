# Stage 1: Build all modules required for user-service
FROM maven:3.9.2 AS build
WORKDIR /app
ENV MAVEN_VERSION=3.9.4
ENV MAVEN_HOME=/usr/share/maven
ENV PATH=${MAVEN_HOME}/bin:${PATH}

# Install required tools
RUN apk add --no-cache curl tar bash

# Download and extract Maven
RUN curl -fsSL https://archive.apache.org/dist/maven/maven-3/${MAVEN_VERSION}/binaries/apache-maven-${MAVEN_VERSION}-bin.tar.gz \
    | tar -xz -C /usr/share \
    && mv /usr/share/apache-maven-${MAVEN_VERSION} /usr/share/maven
# Copy the entire multi-module project
COPY . .

# Build user-service and its dependencies
RUN mvn clean package -DskipTests -pl user-service -am
RUN mvn clean package -DskipTests -pl feed-service -am
RUN mvn clean package -DskipTests -pl tweeting-service -am
# Stage 2: Run user-service
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Copy the built jar from build stage
COPY --from=build /app/user-service/target/*.jar app.jar

EXPOSE 8082
ENTRYPOINT ["java","-jar","app.jar"]
