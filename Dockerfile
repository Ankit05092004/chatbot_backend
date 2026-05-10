# Use lightweight Java image
FROM eclipse-temurin:21-jdk

# App directory inside container
WORKDIR /app

# Copy jar file
COPY target/*.jar app.jar

# Expose Spring Boot port
EXPOSE 8080

# Run app
ENTRYPOINT ["java", "-jar", "app.jar"]