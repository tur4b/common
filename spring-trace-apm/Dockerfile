
# ============================================
# Stage 1: Build Spring Boot application
# ============================================

FROM eclipse-temurin:25-jdk AS build

WORKDIR /workspace

# Copy the Gradle project
COPY . .

# Build executable Spring Boot JAR
RUN chmod +x ./gradlew \
    && ./gradlew --no-daemon clean bootJar


# ============================================
# Stage 2: Runtime image
# ============================================

FROM eclipse-temurin:25-jre AS runtime

WORKDIR /app

# Create a non-root user
RUN groupadd --system spring \
    && useradd --system \
       --gid spring \
       --home-dir /app \
       spring

# Copy executable application JAR
COPY --from=build --chown=spring:spring \
    /workspace/build/libs/app.jar \
    /app/app.jar

# Copy Elastic APM Java Agent
COPY opt/elastic-apm-agent-1.57.2.jar \
    /opt/elastic-apm-agent.jar

# Run as non-root user
USER spring

EXPOSE 8080

# Start application with Elastic APM Java Agent
ENTRYPOINT ["java", "-javaagent:/opt/elastic-apm-agent.jar", "-jar", "/app/app.jar"]
