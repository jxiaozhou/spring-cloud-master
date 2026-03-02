FROM openjdk:17-jdk-alpine

WORKDIR /app

COPY target/eureka-cloud-starter-1.0.0.jar app.jar

EXPOSE 8761

ENTRYPOINT ["java", "-jar", "app.jar"]