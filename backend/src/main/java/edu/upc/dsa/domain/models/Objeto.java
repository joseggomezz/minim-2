package edu.upc.dsa.domain.models;

/**
 * Objeto que se puede comprar en la tienda.
 * Los objetos no dan puntos: dan una ventaja dentro de la partida (campo "ventaja").
 */
public class Objeto {
    private int id;
    private String nombre;
    private String descripcion;
    private double precio;
    private int existencias;
    private String ventaja;

    public Objeto() {
    }

    public Objeto(int id, String nombre, String descripcion, double precio, int existencias) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.existencias = existencias;
    }

    public Objeto(int id, String nombre, String descripcion, double precio, int existencias, String ventaja) {
        this(id, nombre, descripcion, precio, existencias);
        this.ventaja = ventaja;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getExistencias() { return existencias; }
    public void setExistencias(int existencias) { this.existencias = existencias; }

    public String getVentaja() { return ventaja; }
    public void setVentaja(String ventaja) { this.ventaja = ventaja; }

    @Override
    public String toString() {
        return "Objeto [id=" + id + ", nombre=" + nombre + ", precio=" + precio + ", existencias=" + existencias + "]";
    }
}
