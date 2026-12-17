package edu.upc.dsa.services;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;

/**
 * CORS: permite que la API se llame desde páginas o juegos
 * que no están en el mismo servidor (por ejemplo Unity WebGL o la web abierta desde otro puerto).
 * Sin estas cabeceras el navegador bloquea las peticiones de otro origen.
 * Se registra en Main.java (rc.register(CorsFilter.class)).
 */
public class CorsFilter implements ContainerResponseFilter {
    @Override
    public void filter(ContainerRequestContext request, ContainerResponseContext response) {
        response.getHeaders().add("Access-Control-Allow-Origin", "*");
        response.getHeaders().add("Access-Control-Allow-Headers", "origin, content-type, accept, authorization");
        response.getHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
    }
}
