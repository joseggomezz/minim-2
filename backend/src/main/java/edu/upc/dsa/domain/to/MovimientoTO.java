package edu.upc.dsa.domain.to;

import edu.upc.dsa.domain.models.Inventario;

/** Respuesta de una compra o devolución: mensaje, jugador con el saldo actualizado e inventario del objeto. */
public class MovimientoTO {
    private String mensaje;
    private JugadorTO jugador;
    private Inventario inventario;

    public MovimientoTO() {
    }

    public MovimientoTO(String mensaje, JugadorTO jugador, Inventario inventario) {
        this.mensaje = mensaje;
        this.jugador = jugador;
        this.inventario = inventario;
    }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public JugadorTO getJugador() { return jugador; }
    public void setJugador(JugadorTO jugador) { this.jugador = jugador; }

    public Inventario getInventario() { return inventario; }
    public void setInventario(Inventario inventario) { this.inventario = inventario; }
}
