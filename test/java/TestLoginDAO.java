

import jsg.dao.UsuarioDAO;
import jsg.modelo.Usuario;

public class TestLoginDAO {
    public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();

        Usuario usuario = dao.validarUsuario("admin_jsg", "admin123");

        if (usuario != null) {
            System.out.println("✅ Usuario encontrado:");
            System.out.println("ID: " + usuario.getIdUsuario());
            System.out.println("Rol: " + usuario.getRol());
            System.out.println("Fecha registro: " + usuario.getFechaRegistro());
        } else {
            System.out.println("❌ Credenciales incorrectas.");
        }
    }
}
