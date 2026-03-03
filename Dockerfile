# Usa una imagen base de OpenJDK 17
FROM openjdk:17-jdk-slim

# Argumento para el JAR
ARG JAR_FILE=target/*.jar

# Copia el archivo JAR al contenedor
COPY ${JAR_FILE} app.jar

# Expone el puerto 8080
EXPOSE 8080

# Comando para ejecutar la aplicación
ENTRYPOINT ["java","-jar","/app.jar"]
