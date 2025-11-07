package jsg.controlador;

import jsg.dao.UsuarioDAO;
import jsg.modelo.Usuario;
import java.util.List;

public class UsuarioController {
    private UsuarioDAO usuarioDAO;

    public UsuarioController() {
        this.usuarioDAO = new UsuarioDAO();
    }

    /**
     * Registra un nuevo empleado en el sistema
     */
    public boolean registrarEmpleado(String user, String password) {
        // Verificar si el usuario ya existe
        if (usuarioDAO.existeUsuario(user)) {
            return false;
        }
        
        Usuario empleado = new Usuario();
        empleado.setUser(user);
        empleado.setPassword(password);
        empleado.setRol("Empleado");
        
        return usuarioDAO.registrarEmpleado(empleado);
    }

    /**
     * Obtiene todos los empleados registrados
     */
    public List<Usuario> obtenerTodosLosEmpleados() {
        return usuarioDAO.listarEmpleados();
    }

    /**
     * Valida las credenciales de un usuario (para login)
     */
    public Usuario validarUsuario(String user, String password) {
        return usuarioDAO.validarUsuario(user, password);
    }

    /**
     * Verifica si un usuario ya existe
     */
    public boolean existeUsuario(String user) {
        return usuarioDAO.existeUsuario(user);
    }
}