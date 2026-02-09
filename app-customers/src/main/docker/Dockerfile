#docker build -f src/main/docker/Dockerfile -t app-customers .
#docker build -f src/main/docker/Dockerfile -t anthonynarvaezuce/app-customers .
#docker push anthonynarvaezuce/app-customers
FROM eclipse-temurin:21.0.9_10-jre-alpine-3.23

ENV LANGUAGE="en_US:en"

RUN mkdir /app
WORKDIR /app

COPY build/libs/app-customers-0.0.1-SNAPSHOT.jar app.jar


CMD ["java", "-jar", "app.jar"]