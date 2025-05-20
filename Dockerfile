# Use a Java base image
FROM openjdk:17-jdk-alpine

# Set working directory inside the container
WORKDIR /app

# Copy Gradle build output (adjust if needed)
COPY build/libs/*.jar app.jar

# Expose the port your app listens on
EXPOSE 8080

# Run the app
ENTRYPOINT ["java", "-jar", "app.jar"]
