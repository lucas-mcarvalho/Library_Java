FROM eclipse-temurin:17-jdk
COPY target/*.jar library-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java","-jar","/library-0.0.1-SNAPSHOT.jar"]