package jsg.controlador;

import javax.swing.*;
import jsg.dao.UsuarioDAO;
import jsg.modelo.Usuario;
import jsg.vista.*;

public class LoginController {

    private final UsuarioDAO usuarioDAO;

    public LoginController() {
        usuarioDAO = new UsuarioDAO();
    }

    public void login(String user, String password, JFrame ventanaLogin) {
        Usuario usuario = usuarioDAO.validarUsuario(user, password);

        if (usuario != null) {
            JOptionPane.showMessageDialog(null, 
                    "Bienvenido " + usuario.getUser() + " (" + usuario.getRol() + ")", 
                    "Acceso Concedido", JOptionPane.INFORMATION_MESSAGE);

            ventanaLogin.dispose(); 

            
            switch (usuario.getRol()) {
                case "Administrador" -> new FrmHomeAdministrador().setVisible(true);
                case "Supervisor" -> new FrmHomeSupervisor().setVisible(true);
                case "Empleado" -> new FrmHomeEmpleado(usuario.getIdUsuario()).setVisible(true);
            }

        } else {
            JOptionPane.showMessageDialog(null, 
                    "Usuario o contraseña incorrectos.", 
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
