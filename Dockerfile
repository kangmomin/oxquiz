FROM openjdk:18-alpine
ARG JAR_FILE=build/libs/oxquiz-0.0.1-SNAPSHOT.jar
COPY ${JAR_FILE} app.jar
CMD ["java", "-jar", "/app.jar"]