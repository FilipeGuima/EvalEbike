# Build stage
FROM gradle:8.10-jdk21 AS builder
WORKDIR /app
COPY gradlew gradlew
RUN chmod +x gradlew

COPY . .
RUN #./gradlew bootJar
RUN ./gradlew bootJar --stacktrace --info

# Runtime stage
# Use a Java base image
FROM eclipse-temurin:21-jre-alpine
# Set working directory inside the container
WORKDIR /app
# Copy Gradle build output (adjust if needed)
COPY --from=builder /app/build/libs/*.jar app.jar
# Expose the port your app listens on
EXPOSE 8080
# Call env variable
ENV SPRING_PROFILES_ACTIVE="jpa_docker"
# Run the app
ENTRYPOINT ["java", "-jar", "app.jar"]