package edu.upc.dsa.services;

import edu.upc.dsa.domain.models.Jugador;
import edu.upc.dsa.domain.repository.ExamRushManager;
import edu.upc.dsa.domain.repository.ExamRushManagerImpl;
import edu.upc.dsa.domain.requests.LoginRequest;
import edu.upc.dsa.domain.requests.RegistroRequest;
import edu.upc.dsa.domain.to.ErrorTO;
import edu.upc.dsa.domain.to.JugadorTO;
import edu.upc.dsa.exceptions.ExamRushException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Api(value = "/usuarios", description = "Registro e inicio de sesión")
@Path("/usuarios")
public class UsuariosService {

    private final ExamRushManager em;

    public UsuariosService() {
        this.em = ExamRushManagerImpl.getInstance();
    }

    @POST
    @ApiOperation(value = "Registrar un jugador", notes = "La contraseña se envía dos veces (password y password2) y deben coincidir")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Jugador creado", response = JugadorTO.class),
            @ApiResponse(code = 400, message = "Datos incorrectos o contraseñas distintas", response = ErrorTO.class),
            @ApiResponse(code = 409, message = "Email ya registrado", response = ErrorTO.class)
    })
    @Path("/registro")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response registro(RegistroRequest r) {
        if (r == null) return Respuestas.error(400, "Faltan los datos del registro.");
        try {
            Jugador j = this.em.registrar(r.getNombre(), r.getEmail(), r.getPassword(), r.getPassword2());
            return Response.status(201).entity(new JugadorTO(j)).build();
        } catch (ExamRushException e) {
            return Respuestas.error(e);
        }
    }

    @POST
    @ApiOperation(value = "Iniciar sesión", notes = "Comprueba email y contraseña")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Login correcto", response = JugadorTO.class),
            @ApiResponse(code = 401, message = "Email o contraseña incorrectos", response = ErrorTO.class)
    })
    @Path("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(LoginRequest r) {
        if (r == null) return Respuestas.error(400, "Faltan el email y la contraseña.");
        try {
            Jugador j = this.em.login(r.getEmail(), r.getPassword());
            return Response.status(200).entity(new JugadorTO(j)).build();
        } catch (ExamRushException e) {
            return Respuestas.error(e);
        }
    }
}
