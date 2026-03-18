FROM eclipse-temurin:18-jdk-alpine
MAINTAINER "Mukesh Rakh Date : 19-03-2026"
COPY target/sb-mysql-docker-app.jar  /usr/app/
WORKDIR /usr/app/
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "sb-mysql-docker-app.jar"]
