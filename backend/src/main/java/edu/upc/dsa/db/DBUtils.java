package edu.upc.dsa.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Datos de conexión a MariaDB.
 *
 * Cada valor se lee, por este orden, de: propiedad de Java (-Ddb.host=...), variable de entorno
 * (DB_HOST, DB_PORT, DB_NAME, DB_USER, DB_PASS) o el valor por defecto de abajo
 * (los del script backend/db/schema.sql). Así el mismo código sirve en local y en producción.
 */
public class DBUtils {
    public static final String DB_NAME = config("db.name", "DB_NAME", "examrush");
    public static final String DB_HOST = config("db.host", "DB_HOST", "127.0.0.1");
    public static final String DB_USER = config("db.user", "DB_USER", "examrush");
    public static final String DB_PASS = config("db.password", "DB_PASS", "examrush");
    public static final String DB_PORT = config("db.port", "DB_PORT", "3306");

    private DBUtils() {
    }

    private static String config(String systemProperty, String envVar, String defaultValue) {
        String value = System.getProperty(systemProperty);
        if (value == null || value.isEmpty()) value = System.getenv(envVar);
        if (value == null || value.isEmpty()) return defaultValue;
        return value;
    }

    public static String getDb() { return DB_NAME; }
    public static String getDbHost() { return DB_HOST; }
    public static String getDbUser() { return DB_USER; }
    public static String getDbPasswd() { return DB_PASS; }
    public static String getDbPort() { return DB_PORT; }

    public static String getUrl() {
        return "jdbc:mariadb://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME;
    }

    public static Connection getConnection() throws SQLException {
        // Timeouts cortos: si MariaDB no responde, la API no se queda colgada esperando
        return DriverManager.getConnection(getUrl() + "?connectTimeout=2000&socketTimeout=5000", DB_USER, DB_PASS);
    }

    /** true si se puede conectar a la base de datos (lo usan los tests para saltarse si no hay MariaDB). */
    public static boolean isAvailable() {
        try (Connection c = getConnection()) {
            return c.isValid(2);
        } catch (SQLException e) {
            return false;
        }
    }
}
