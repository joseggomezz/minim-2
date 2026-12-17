package edu.upc.dsa.orm;

import edu.upc.dsa.db.DBUtils;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Crea sesiones del ORM: cada sesión tiene su propia conexión JDBC a MariaDB.
 */
public class FactorySession {

    private FactorySession() {
    }

    public static Session openSession() {
        try {
            Connection conn = DBUtils.getConnection();
            return new SessionImpl(conn);
        } catch (SQLException e) {
            throw new OrmException("No se ha podido conectar con la base de datos " + DBUtils.getUrl(), e);
        }
    }
}
