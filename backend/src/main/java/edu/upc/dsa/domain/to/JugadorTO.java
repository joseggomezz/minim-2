package edu.upc.dsa.domain.to;

import edu.upc.dsa.domain.models.Jugador;

/** Datos públicos de un jugador (sin la contraseña). */
public class JugadorTO {
    private int id;
    private String nombre;
    private String email;
    private double saldo;

    public JugadorTO() {
    }

    public JugadorTO(Jugador j) {
        this.id = j.getId();
        this.nombre = j.getNombre();
        this.email = j.getEmail();
        this.saldo = j.getSaldo();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
}
