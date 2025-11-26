
FROM openjdk:11
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} alif-classes-service-snapshot.jar
ENTRYPOINT ["java","-jar","alif-classes-service-snapshot.jar"]
EXPOSE 8086