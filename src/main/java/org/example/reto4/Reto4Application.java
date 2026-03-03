package org.example.reto4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación Turismo App (Reto 5).
 * Punto de entrada de la aplicación Spring Boot que gestiona hoteles y reservas
 * turísticas.
 *
 * <p>
 * Esta aplicación utiliza:
 * </p>
 * <ul>
 * <li><b>Spring MVC + Thymeleaf</b>: Para las vistas web de gestión de
 * hoteles.</li>
 * <li><b>Spring Data MongoDB</b>: Para la persistencia de datos en MongoDB
 * Atlas.</li>
 * <li><b>Spring Security</b>: Para la autenticación y autorización de
 * usuarios.</li>
 * <li><b>API REST</b>: Para la gestión de reservas.</li>
 * </ul>
 *
 * @see org.example.reto4.Security.SecurityConfig
 * @see org.example.reto4.MongoConfig
 */
@SpringBootApplication
public class Reto4Application {

    /**
     * Método principal que inicia la aplicación Spring Boot.
     * Configura y lanza el contexto de la aplicación con todos los beans,
     * controladores y configuraciones auto-detectados.
     *
     * @param args Argumentos de línea de comandos pasados al iniciar la aplicación.
     */
    public static void main(String[] args) {
        SpringApplication.run(Reto4Application.class, args);
    }

}
