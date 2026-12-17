package edu.upc.dsa.exceptions;

/** Datos de la petición incorrectos (HTTP 400). */
public class DatosIncorrectosException extends ExamRushException {
    public DatosIncorrectosException(String mensaje) {
        super(400, mensaje);
    }
}
