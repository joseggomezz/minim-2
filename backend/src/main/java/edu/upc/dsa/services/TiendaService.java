package edu.upc.dsa.services;

import edu.upc.dsa.domain.models.Inventario;
import edu.upc.dsa.domain.models.Objeto;
import edu.upc.dsa.domain.repository.ExamRushManager;
import edu.upc.dsa.domain.repository.ExamRushManagerImpl;
import edu.upc.dsa.domain.requests.MovimientoRequest;
import edu.upc.dsa.domain.to.ErrorTO;
import edu.upc.dsa.domain.to.JugadorTO;
import edu.upc.dsa.domain.to.MovimientoTO;
import edu.upc.dsa.exceptions.ExamRushException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Api(value = "/tienda", description = "Catálogo, compras y devoluciones")
@Path("/tienda")
public class TiendaService {

    private final ExamRushManager em;

    public TiendaService() {
        this.em = ExamRushManagerImpl.getInstance();
        // Objetos de la tienda: no dan puntos, dan una ventaja en la partida.
        if (em.numObjetos() == 0) {
            this.em.addObjeto("Apuntes de Java", "Resumen para estudiar más rápido.", 20.0, 25,
                    "Los libros valen el doble durante 10 segundos");
            this.em.addObjeto("Café de biblioteca", "Te mantiene despierto durante la partida.", 10.0, 40,
                    "+10 segundos de partida");
            this.em.addObjeto("Cuaderno técnico", "Organiza tus apuntes antes del examen.", 30.0, 15,
                    "Escudo: ignora la siguiente distracción");
        }
    }

    @GET
    @ApiOperation(value = "Listar los objetos de la tienda", notes = "Cada objeto indica la ventaja que da en la partida")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Lista de objetos", response = Objeto.class, responseContainer = "List")
    })
    @Path("/objetos")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getObjetos() {
        List<Objeto> objetos = this.em.getObjetos();
        GenericEntity<List<Objeto>> entity = new GenericEntity<List<Objeto>>(objetos) {};
        return Response.status(200).entity(entity).build();
    }

    @POST
    @ApiOperation(value = "Comprar un objeto", notes = "Resta el precio del saldo y añade el objeto al inventario")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Compra realizada", response = MovimientoTO.class),
            @ApiResponse(code = 400, message = "Cantidad incorrecta", response = ErrorTO.class),
            @ApiResponse(code = 404, message = "Jugador u objeto inexistente", response = ErrorTO.class),
            @ApiResponse(code = 409, message = "Saldo o existencias insuficientes", response = ErrorTO.class)
    })
    @Path("/compras")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response comprar(MovimientoRequest r) {
        if (r == null) return Respuestas.error(400, "Faltan los datos de la compra.");
        try {
            Inventario inv = this.em.comprar(r.getJugadorId(), r.getObjetoId(), r.getCantidad());
            JugadorTO jugador = new JugadorTO(this.em.getJugador(r.getJugadorId()));
            return Response.status(200).entity(new MovimientoTO("Compra realizada.", jugador, inv)).build();
        } catch (ExamRushException e) {
            return Respuestas.error(e);
        }
    }

    @POST
    @ApiOperation(value = "Devolver un objeto comprado", notes = "Devuelve el precio al saldo y repone las existencias")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Devolución realizada", response = MovimientoTO.class),
            @ApiResponse(code = 400, message = "Cantidad incorrecta", response = ErrorTO.class),
            @ApiResponse(code = 404, message = "Jugador u objeto inexistente", response = ErrorTO.class),
            @ApiResponse(code = 409, message = "No tiene tantas unidades", response = ErrorTO.class)
    })
    @Path("/devoluciones")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response devolver(MovimientoRequest r) {
        if (r == null) return Respuestas.error(400, "Faltan los datos de la devolución.");
        try {
            Inventario inv = this.em.devolver(r.getJugadorId(), r.getObjetoId(), r.getCantidad());
            JugadorTO jugador = new JugadorTO(this.em.getJugador(r.getJugadorId()));
            return Response.status(200).entity(new MovimientoTO("Devolución realizada.", jugador, inv)).build();
        } catch (ExamRushException e) {
            return Respuestas.error(e);
        }
    }
}
