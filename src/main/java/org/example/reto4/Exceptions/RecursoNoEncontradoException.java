package org.example.reto4.Exceptions;

/**
 * Excepción personalizada que se lanza cuando un recurso solicitado no se
 * encuentra
 * en la base de datos (por ejemplo, un hotel o una reserva con un ID
 * inexistente).
 *
 * <p>
 * Extiende {@link RuntimeException} para ser una excepción no verificada
 * (unchecked),
 * lo que permite su uso sin necesidad de declararla en la firma de los métodos.
 * </p>
 *
 * <p>
 * Esta excepción es capturada por
 * {@link GlobalExceptionHandler#handleNotFound(RecursoNoEncontradoException)}
 * y convertida en una respuesta HTTP 404 (Not Found).
 * </p>
 *
 * @see GlobalExceptionHandler
 */
public class RecursoNoEncontradoException extends RuntimeException {

    /**
     * Crea una nueva excepción con el mensaje descriptivo proporcionado.
     *
     * @param mensaje El mensaje que describe qué recurso no fue encontrado.
     */
    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
