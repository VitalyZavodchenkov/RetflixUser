FROM bellsoft/liberica-openjdk-alpine:21
COPY target/RetflixUser-0.0.1-SNAPSHOT.jar RetflixUser-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "RetflixUser-0.0.1-SNAPSHOT.jar"]