FROM maven:3.9.8-eclipse-temurin-21 AS build

RUN mkdir -p /app
COPY pom.xml /app
WORKDIR /app
RUN mvn verify --fail-never

COPY src /app/src
RUN mvn clean install -U -DskipTests

FROM eclipse-temurin:21
COPY --from=build /app/target/demo-0.0.1-SNAPSHOT.jar /app/app.jar

WORKDIR /app

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]

