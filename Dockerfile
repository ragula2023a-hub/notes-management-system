FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/notes-management-system-1.0.0-jar-with-dependencies.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
