# ============================
# 1. Build stage (Gradle)
# ============================
#FROM gradle:8.8-jdk17 AS builder
FROM gradle:8.8-jdk21 AS builder
WORKDIR /app

# Copy only build files first (for better caching)
COPY build.gradle settings.gradle gradlew ./
COPY gradle ./gradle

# Download dependencies (cached if no change)
RUN ./gradlew dependencies --no-daemon || true

# Copy source code
COPY src ./src

# Build the Spring Boot fat jar
RUN ./gradlew bootJar --no-daemon

# ============================
# 2. Runtime stage
# ============================
#FROM openjdk:17-jdk-slim
FROM openjdk:21-jdk-slim
WORKDIR /app

# Copy jar from builder
COPY --from=builder /app/build/libs/*.jar app.jar

# Expose Spring Boot default port
EXPOSE 4000

# Run the service
ENTRYPOINT ["java", "-jar", "app.jar"]