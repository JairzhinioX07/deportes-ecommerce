package co.edu.sena.deportes.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Fábrica de conexiones JDBC hacia PostgreSQL.
 * Las credenciales se leen de variables de entorno para no
 * dejar contraseñas escritas en el código fuente ni en Git.
 */
public final class ConexionBd {

    private static final String URL =
            System.getenv().getOrDefault("DB_URL",
                    "jdbc:postgresql://localhost:5432/deportes_db");
    private static final String USUARIO =
            System.getenv().getOrDefault("DB_USER", "postgres");
    private static final String CLAVE =
            System.getenv().getOrDefault("DB_PASSWORD", "");

    private ConexionBd() {
        // Clase de utilidad: no se instancia.
    }

    /** Abre una conexión nueva; quien la solicita debe cerrarla. */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
