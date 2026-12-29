# Dockerfile
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY . .
RUN chmod +x gradlew && ./gradlew bootJar --no-daemon

FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
# The settings live next to the jar, not inside it
COPY application*.yml ./
ENTRYPOINT ["java", "-jar", "app.jar"]
