package edu.upc.dsa.exceptions;

/** El jugador no existe (HTTP 404). */
public class JugadorNotFoundException extends ExamRushException {
    public JugadorNotFoundException(String mensaje) {
        super(404, mensaje);
    }
}
