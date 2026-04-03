FROM gradle:8.7-jdk17 AS build
WORKDIR /app
COPY . .
RUN gradle :mentor-api:bootJar -x test --no-daemon

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/mentor-api/build/libs/mentor-api-*.jar app.jar
EXPOSE 8090
ENTRYPOINT ["java", "-jar", "app.jar"]
