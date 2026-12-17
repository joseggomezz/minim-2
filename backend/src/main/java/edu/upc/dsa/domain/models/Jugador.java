package edu.upc.dsa.domain.models;

/**
 * Jugador registrado. La contraseña se guarda cifrada (hash), nunca en claro,
 * y no se devuelve en la API (para eso está JugadorTO).
 */
public class Jugador {
    public static final double SALDO_INICIAL = 100.0;

    private int id;
    private String nombre;
    private String email;
    private String passwordHash;
    private double saldo;

    public Jugador() {
    }

    public Jugador(int id, String nombre, String email, String passwordHash) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.passwordHash = passwordHash;
        this.saldo = SALDO_INICIAL;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    @Override
    public String toString() {
        return "Jugador [id=" + id + ", nombre=" + nombre + ", email=" + email + ", saldo=" + saldo + "]";
    }
}
