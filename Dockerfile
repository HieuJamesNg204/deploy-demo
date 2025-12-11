FROM eclipse-temurin:17-jre
WORKDIR /app
COPY ./target/deploy-demo-0.0.1-SNAPSHOT.jar /app
EXPOSE 8080
CMD ["java", "-jar", "deploy-demo-0.0.1-SNAPSHOT.jar"]