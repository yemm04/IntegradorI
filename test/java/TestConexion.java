


import jsg.modelo.ConexionBD;
import java.sql.Connection;

public class TestConexion {
    public static void main(String[] args) {
        Connection con = ConexionBD.getInstancia();
        if (con != null) {
            System.out.println("Prueba exitosa de conexión a la BD.");
        } else {
            System.out.println(" No se pudo establecer conexión.");
        }
    }
}
