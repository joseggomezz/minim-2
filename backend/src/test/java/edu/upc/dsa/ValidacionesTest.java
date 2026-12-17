package edu.upc.dsa;

import edu.upc.dsa.exceptions.DatosIncorrectosException;
import edu.upc.dsa.util.Validaciones;
import org.junit.Assert;
import org.junit.Test;

public class ValidacionesTest {

    @Test
    public void nombre() throws Exception {
        Validaciones.validarNombre("Marc Sans");
        Validaciones.validarNombre("José 2");
        Assert.assertThrows(DatosIncorrectosException.class, () -> Validaciones.validarNombre("M"));
        Assert.assertThrows(DatosIncorrectosException.class, () -> Validaciones.validarNombre("<script>"));
        Assert.assertThrows(DatosIncorrectosException.class, () -> Validaciones.validarNombre(null));
    }

    @Test
    public void email() throws Exception {
        Validaciones.validarEmail("marc@estudiantat.upc.edu");
        Assert.assertThrows(DatosIncorrectosException.class, () -> Validaciones.validarEmail("marc@upc"));
        Assert.assertThrows(DatosIncorrectosException.class, () -> Validaciones.validarEmail("marc upc@upc.edu"));
        Assert.assertThrows(DatosIncorrectosException.class, () -> Validaciones.validarEmail(""));
    }

    @Test
    public void password() throws Exception {
        Validaciones.validarPassword("exam1234");
        Assert.assertThrows(DatosIncorrectosException.class, () -> Validaciones.validarPassword("abcdefgh"));
        Assert.assertThrows(DatosIncorrectosException.class, () -> Validaciones.validarPassword("12345678"));
        Assert.assertThrows(DatosIncorrectosException.class, () -> Validaciones.validarPassword("a1"));
        Assert.assertThrows(DatosIncorrectosException.class, () ->
                Validaciones.validarPasswordsIguales("exam1234", "exam12345"));
    }

    @Test
    public void numeros() throws Exception {
        Validaciones.validarCantidad(1);
        Validaciones.validarCantidad(10);
        Assert.assertThrows(DatosIncorrectosException.class, () -> Validaciones.validarCantidad(0));
        Assert.assertThrows(DatosIncorrectosException.class, () -> Validaciones.validarCantidad(11));
        Assert.assertThrows(DatosIncorrectosException.class, () -> Validaciones.validarPuntuacion(-1));
        Assert.assertThrows(DatosIncorrectosException.class, () -> Validaciones.validarId(0, "jugadorId"));
    }
}
