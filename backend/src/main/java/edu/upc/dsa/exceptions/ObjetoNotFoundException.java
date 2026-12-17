package edu.upc.dsa.exceptions;

/** El objeto no existe (HTTP 404). */
public class ObjetoNotFoundException extends ExamRushException {
    public ObjetoNotFoundException(String mensaje) {
        super(404, mensaje);
    }
}
