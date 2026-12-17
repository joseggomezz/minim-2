package edu.upc.dsa.exceptions;

/**
 * Excepción base del proyecto. Cada subclase indica el código HTTP que le corresponde,
 * así los servicios REST pueden responder con el status correcto.
 */
public class ExamRushException extends Exception {
    private final int status;

    public ExamRushException(int status, String mensaje) {
        super(mensaje);
        this.status = status;
    }

    public int getStatus() {
        return status;
    }
}
