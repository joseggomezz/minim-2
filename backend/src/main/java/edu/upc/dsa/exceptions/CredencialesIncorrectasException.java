package edu.upc.dsa.exceptions;

/** Email o contraseña incorrectos (HTTP 401). */
public class CredencialesIncorrectasException extends ExamRushException {
    public CredencialesIncorrectasException(String mensaje) {
        super(401, mensaje);
    }
}
