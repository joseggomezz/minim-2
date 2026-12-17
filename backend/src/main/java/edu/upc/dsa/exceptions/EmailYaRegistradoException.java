package edu.upc.dsa.exceptions;

/** Ya hay una cuenta con ese email (HTTP 409). */
public class EmailYaRegistradoException extends ExamRushException {
    public EmailYaRegistradoException(String mensaje) {
        super(409, mensaje);
    }
}
