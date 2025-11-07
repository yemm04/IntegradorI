package jsg.modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

   
    private static final String URL = "jdbc:mysql://localhost:3306/sistema_tareas_jsg";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Singleton
    private static Connection conexion = null;

    private ConexionBD() {
        
    }

    public static Connection getInstancia() {
        try {
            if (conexion == null || conexion.isClosed()) {
                conexion = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Conexión establecida correctamente a la base de datos.");
            }
        } catch (SQLException e) {
            System.err.println(" Error al conectar con la base de datos: " + e.getMessage());
        }
        return conexion;
    }
}
