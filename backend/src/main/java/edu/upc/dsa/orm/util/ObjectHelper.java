package edu.upc.dsa.orm.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

/**
 * Utilidades de reflexión (java.lang.reflect) para leer y escribir atributos de cualquier objeto
 * llamando a sus getters y setters, sin saber de qué clase es.
 */
public class ObjectHelper {

    private ObjectHelper() {
    }

    /** Atributos de la clase que se guardan en la base de datos (los static, como constantes, no). */
    public static String[] getFields(Class<?> theClass) {
        List<String> campos = new ArrayList<>();
        for (Field f : theClass.getDeclaredFields()) {
            if (!Modifier.isStatic(f.getModifiers())) campos.add(f.getName());
        }
        return campos.toArray(new String[0]);
    }

    /** getter(jugador, "nombre") equivale a jugador.getNombre() */
    public static Object getter(Object object, String property) {
        for (String prefijo : new String[]{"get", "is"}) {
            Method m = buscarMetodo(object.getClass(), prefijo + property, 0);
            if (m != null) {
                try {
                    return m.invoke(object);
                } catch (ReflectiveOperationException e) {
                    throw new IllegalStateException("No se puede leer " + property, e);
                }
            }
        }
        throw new IllegalArgumentException("No existe getter para " + property + " en " + object.getClass().getSimpleName());
    }

    /** setter(jugador, "nombre", "Toni") equivale a jugador.setNombre("Toni") */
    public static void setter(Object object, String property, Object value) {
        Method m = buscarMetodo(object.getClass(), "set" + property, 1);
        if (m == null) return;   // columna sin atributo en la clase: se ignora
        try {
            m.invoke(object, convertir(value, m.getParameterTypes()[0]));
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("No se puede escribir " + property, e);
        }
    }

    // Busca el método sin distinguir mayúsculas (la columna "passwordhash" encuentra setPasswordHash)
    private static Method buscarMetodo(Class<?> theClass, String nombre, int numParametros) {
        for (Method m : theClass.getMethods()) {
            if (m.getName().equalsIgnoreCase(nombre) && m.getParameterCount() == numParametros) return m;
        }
        return null;
    }

    // MariaDB devuelve, por ejemplo, Long o BigDecimal; se adapta al tipo del atributo Java
    private static Object convertir(Object value, Class<?> tipo) {
        if (value == null || tipo.isInstance(value)) return value;
        if (value instanceof Number) {
            Number n = (Number) value;
            if (tipo == int.class || tipo == Integer.class) return n.intValue();
            if (tipo == double.class || tipo == Double.class) return n.doubleValue();
            if (tipo == long.class || tipo == Long.class) return n.longValue();
            if (tipo == float.class || tipo == Float.class) return n.floatValue();
            if (tipo == boolean.class || tipo == Boolean.class) return n.intValue() != 0;
        }
        if (tipo == String.class) return value.toString();
        return value;
    }
}
