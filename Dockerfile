# Build stage
FROM gradle:8.2.1-jdk17 AS builder
WORKDIR /app
COPY . .
RUN chmod +x ./gradlew && ./gradlew bootJar --no-daemon

# Runtime stage
# Use a Java base image
FROM eclipse-temurin:17-jre-alpine
# Set working directory inside the container
WORKDIR /app
# Copy Gradle build output (adjust if needed)
COPY --from=builder /app/build/libs/*.jar app.jar
# Expose the port your app listens on
EXPOSE 8080
# Run the app
ENTRYPOINT ["java", "-jar", "app.jar"]
