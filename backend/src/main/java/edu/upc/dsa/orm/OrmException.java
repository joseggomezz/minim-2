package edu.upc.dsa.orm;

/** Error de base de datos dentro del ORM (envuelve la SQLException). */
public class OrmException extends RuntimeException {
    public OrmException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
