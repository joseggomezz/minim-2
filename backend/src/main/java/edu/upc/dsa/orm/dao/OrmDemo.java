package edu.upc.dsa.orm.dao;

import edu.upc.dsa.db.DBUtils;
import edu.upc.dsa.domain.models.Jugador;
import edu.upc.dsa.util.PasswordUtils;

/**
 * Demo para comprobar la conexión Java - MariaDB y el insert con el DAO.
 * Ejecutar desde IntelliJ (botón ▶ de este main) con MariaDB arrancado y db/schema.sql cargado.
 */
public class OrmDemo {
    public static void main(String[] args) {
        System.out.println("Conectando a " + DBUtils.getUrl() + " ...");
        if (!DBUtils.isAvailable()) {
            System.out.println("No hay conexión. ¿Está MariaDB arrancado y se ha ejecutado db/schema.sql?");
            return;
        }
        IJugadorDAO dao = new JugadorDAOImpl();
        String email = "demo" + System.currentTimeMillis() + "@examrush.es";
        int id = dao.addJugador("Demo ORM", email, PasswordUtils.hash("exam1234"));
        System.out.println("INSERT hecho. Nuevo jugador con id " + id);
        System.out.println("SELECT por email: " + dao.getJugadorByEmail(email));
        System.out.println("Jugadores en la BD:");
        for (Jugador j : dao.getJugadores()) System.out.println("  " + j);
    }
}
