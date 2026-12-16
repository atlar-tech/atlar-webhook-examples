FROM docker.io/library/amazoncorretto:25-alpine-jdk@sha256:1124f698f69d2185828dbd1a1ebeb9aee21884ac64bed7af3deeafd20b21a9dc AS build
WORKDIR /src
COPY ./gradle ./gradle
COPY ./gradlew .
RUN ./gradlew --version --no-daemon
COPY . .
RUN ./gradlew bootJar --no-daemon

FROM docker.io/library/amazoncorretto:25-al2023-headless@sha256:041717700e8469b26cbc9cef74db5f5610bcd4516e54458db1a55d29677f7aa4
COPY --from=build /src/build/libs/spring-boot-webhook-0.0.1-SNAPSHOT.jar /app.jar
CMD ["java", "-jar", "/app.jar"]
