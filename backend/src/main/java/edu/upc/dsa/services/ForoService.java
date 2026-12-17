package edu.upc.dsa.services;

import edu.upc.dsa.domain.to.MensajeForoTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.apache.log4j.Logger;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;

/**
 * Foro de la comunidad (segundo mínimo). Ruta dummy: no hay base de datos,
 * devuelve unos mensajes fijos y escribe en la consola que se ha pedido el foro.
 */
@Api(value = "/forum", description = "Mensajes del foro de la comunidad")
@Path("/forum")
public class ForoService {

    final static Logger logger = Logger.getLogger(ForoService.class);

    @GET
    @ApiOperation(value = "Consultar los mensajes del foro")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Mensajes del foro", response = MensajeForoTO.class, responseContainer = "List")
    })
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMensajes() {
        logger.info("GET /forum: se pide la lista de mensajes del foro");
        List<MensajeForoTO> mensajes = new ArrayList<>();
        mensajes.add(new MensajeForoTO("¿Alguien ha pasado el nivel de DSA? Las distracciones van muy rápido", "marc", "2026-12-15 18:30"));
        mensajes.add(new MensajeForoTO("Usad el café antes del nivel 5, os da 10 segundos más", "dani", "2026-12-16 10:12"));
        mensajes.add(new MensajeForoTO("Por fin tres estrellas en IO!", "jose", "2026-12-17 09:45"));
        GenericEntity<List<MensajeForoTO>> entity = new GenericEntity<List<MensajeForoTO>>(mensajes) {};
        return Response.status(200).entity(entity).build();
    }
}
