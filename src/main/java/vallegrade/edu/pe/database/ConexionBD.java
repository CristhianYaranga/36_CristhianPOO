package vallegrade.edu.pe.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3307/bd_tienda";
    private static final String USER = "root";  // tu usuario MySQL
    private static final String PASS = "738319"; // tu contraseña

    public static Connection getConexion() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("✅ Conexión exitosa a la BD");
        } catch (Exception e) {
            System.out.println("❌ Error en la conexión: " + e.getMessage());
        }
        return con;
    }
}
