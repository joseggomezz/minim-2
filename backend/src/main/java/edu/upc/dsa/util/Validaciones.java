package edu.upc.dsa.util;

import edu.upc.dsa.exceptions.DatosIncorrectosException;

import java.util.regex.Pattern;

/**
 * Validaciones de servidor. Son las mismas reglas que valida la web en el cliente
 * (public/js/validaciones.js), pero aquí se vuelven a comprobar porque cualquiera
 * puede saltarse la web y llamar a la API directamente (Swagger, Postman, curl...).
 */
public class Validaciones {

    // 2-30 caracteres: letras (también con acento), números y espacios
    public static final Pattern NOMBRE = Pattern.compile("^[A-Za-zÀ-ÿ0-9 ]{2,30}$");
    // texto@texto.dominio (sin espacios)
    public static final Pattern EMAIL = Pattern.compile("^[^\\s@]{1,64}@[^\\s@]+\\.[^\\s@]{2,}$");
    // 6-30 caracteres con al menos una letra y un número
    public static final Pattern PASSWORD = Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d).{6,30}$");

    public static final int EMAIL_MAX = 80;
    public static final int CANTIDAD_MAX = 10;
    public static final int PUNTUACION_MAX = 100000;

    private Validaciones() {
    }

    public static void validarNombre(String nombre) throws DatosIncorrectosException {
        if (nombre == null || !NOMBRE.matcher(nombre.trim()).matches())
            throw new DatosIncorrectosException("El nombre debe tener entre 2 y 30 letras, números o espacios.");
    }

    public static void validarEmail(String email) throws DatosIncorrectosException {
        if (email == null || email.trim().length() > EMAIL_MAX || !EMAIL.matcher(email.trim()).matches())
            throw new DatosIncorrectosException("El email no es válido.");
    }

    public static void validarPassword(String password) throws DatosIncorrectosException {
        if (password == null || !PASSWORD.matcher(password).matches())
            throw new DatosIncorrectosException(
                    "La contraseña debe tener entre 6 y 30 caracteres, con al menos una letra y un número.");
    }

    public static void validarPasswordsIguales(String password, String password2) throws DatosIncorrectosException {
        if (password2 == null || !password2.equals(password))
            throw new DatosIncorrectosException("Las contraseñas no coinciden.");
    }

    public static void validarId(int id, String campo) throws DatosIncorrectosException {
        if (id < 1) throw new DatosIncorrectosException("El campo " + campo + " no es válido.");
    }

    public static void validarCantidad(int cantidad) throws DatosIncorrectosException {
        if (cantidad < 1 || cantidad > CANTIDAD_MAX)
            throw new DatosIncorrectosException("La cantidad debe estar entre 1 y " + CANTIDAD_MAX + ".");
    }

    public static void validarPuntuacion(int puntuacion) throws DatosIncorrectosException {
        if (puntuacion < 0 || puntuacion > PUNTUACION_MAX)
            throw new DatosIncorrectosException("La puntuación debe estar entre 0 y " + PUNTUACION_MAX + ".");
    }
}
