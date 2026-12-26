FROM docker.io/library/eclipse-temurin:21-jre
WORKDIR /app
COPY target/zipnest.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]