FROM docker.io/library/amazoncorretto:27-alpine-jdk@sha256:2a1963f0f2748128ca5ca81cc9ea69f26f1af4be481997afb04e8fb32f19aa4f AS build
WORKDIR /src
COPY ./gradle ./gradle
COPY ./gradlew .
RUN ./gradlew --version --no-daemon
COPY . .
RUN ./gradlew bootJar --no-daemon

FROM docker.io/library/amazoncorretto:26-al2023-headless@sha256:b0da2eb05aadd56d17c7644a8f0aaa08b8de145fc64f708741fac06442bd0ef0
COPY --from=build /src/build/libs/spring-boot-webhook-0.0.1-SNAPSHOT.jar /app.jar
CMD ["java", "-jar", "/app.jar"]
