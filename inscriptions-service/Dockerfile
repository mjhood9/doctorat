# Étape 1 : Utiliser une image Maven pour compiler le projet
FROM maven:3.8.6-openjdk-11-slim AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

# Étape 2 : Utiliser une image Java légère pour exécuter l'application
FROM openjdk:11-jre-slim
WORKDIR /app
# Copier le fichier JAR construit à l'étape 1
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "/app.jar"]