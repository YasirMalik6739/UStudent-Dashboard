FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY StudentServer.java .
RUN javac StudentServer.java
EXPOSE 8080
CMD ["java", "StudentServer"]