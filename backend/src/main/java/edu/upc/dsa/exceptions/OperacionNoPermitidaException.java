package edu.upc.dsa.exceptions;

/** Saldo o existencias insuficientes, o devolución no permitida (HTTP 409). */
public class OperacionNoPermitidaException extends ExamRushException {
    public OperacionNoPermitidaException(String mensaje) {
        super(409, mensaje);
    }
}
