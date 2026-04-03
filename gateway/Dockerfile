FROM gradle:8.7-jdk17 AS build
WORKDIR /app
COPY . .
RUN gradle :gateway:bootJar -x test --no-daemon

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/gateway/build/libs/gateway-*.jar app.jar
EXPOSE 8095
ENTRYPOINT ["java", "-jar", "app.jar"]
