package edu.upc.dsa.services;

import edu.upc.dsa.domain.to.ErrorTO;
import edu.upc.dsa.exceptions.ExamRushException;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * Ayudas para construir las respuestas de error con el mismo formato JSON en todos los servicios.
 */
final class Respuestas {
    private Respuestas() {
    }

    static Response error(ExamRushException e) {
        return error(e.getStatus(), e.getMessage());
    }

    static Response error(int status, String mensaje) {
        return Response.status(status).entity(new ErrorTO(status, mensaje)).type(MediaType.APPLICATION_JSON).build();
    }
}
