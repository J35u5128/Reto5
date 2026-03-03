package org.example.reto4.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * Manejador global de excepciones para los controladores REST de la aplicación.
 * Intercepta las excepciones lanzadas por los controladores y las convierte en
 * respuestas HTTP con un cuerpo JSON estructurado que contiene un código de
 * error
 * y un mensaje descriptivo.
 *
 * <p>
 * Excepciones manejadas:
 * </p>
 * <ul>
 * <li>{@link RecursoNoEncontradoException}: Respuesta 404 Not Found.</li>
 * <li>{@link MethodArgumentNotValidException}: Respuesta 400 Bad Request
 * (errores de validación).</li>
 * <li>{@link Exception}: Respuesta 500 Internal Server Error (errores
 * genéricos).</li>
 * </ul>
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja las excepciones de recurso no encontrado.
     * Devuelve una respuesta HTTP 404 con un cuerpo JSON que indica el error.
     *
     * @param ex La excepción {@link RecursoNoEncontradoException} lanzada.
     * @return Una respuesta HTTP 404 con un mapa que contiene el tipo de error y el
     *         mensaje.
     */
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(RecursoNoEncontradoException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("error", "NOT_FOUND");
        body.put("mensaje", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    /**
     * Maneja las excepciones de validación de argumentos de métodos.
     * Se activa cuando un objeto anotado con {@code @Valid} no pasa la validación.
     * Devuelve una respuesta HTTP 400 con los detalles de los errores de
     * validación.
     *
     * @param ex La excepción {@link MethodArgumentNotValidException} con los
     *           errores de validación.
     * @return Una respuesta HTTP 400 con un mapa que contiene el tipo de error y
     *         los detalles de validación.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("error", "VALIDATION_ERROR");
        body.put("mensaje", ex.getBindingResult().toString());
        return ResponseEntity.badRequest().body(body);
    }

    /**
     * Manejador genérico para cualquier excepción no capturada por los otros
     * manejadores.
     * Actúa como red de seguridad para evitar que errores internos expongan
     * detalles sensibles.
     * Devuelve una respuesta HTTP 500.
     *
     * @param ex La excepción genérica capturada.
     * @return Una respuesta HTTP 500 con un mapa que contiene el tipo de error y el
     *         mensaje.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneric(Exception ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("error", "INTERNAL_ERROR");
        body.put("mensaje", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}
