# Usa una imagen base de OpenJDK 17
FROM openjdk:17-jdk-slim

# Establece el directorio de trabajo en /app
WORKDIR /app

# Copia el archivo JAR de la aplicación al contenedor
# La ruta del JAR puede variar dependiendo de la configuración de tu build (Maven/Gradle)
# Asegúrate de que coincida con el nombre y la ruta de tu archivo JAR
COPY target/Reto5-0.0.1-SNAPSHOT.jar app.jar

# Expone el puerto en el que se ejecuta la aplicación
EXPOSE 8080

# Comando para ejecutar la aplicación
ENTRYPOINT ["java","-jar","app.jar"]
