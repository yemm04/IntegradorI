package jsg.dao;

import jsg.modelo.ConexionBD;
import jsg.modelo.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    private Connection conexion;

    public UsuarioDAO() {
        conexion = ConexionBD.getInstancia();
    }

    // Método para validar usuario en login 
    public Usuario validarUsuario(String user, String password) {
        Usuario usuario = null;
        String sql = "SELECT * FROM usuario WHERE user = ? AND password = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, user);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setUser(rs.getString("user"));
                usuario.setPassword(rs.getString("password"));
                usuario.setRol(rs.getString("rol"));
                usuario.setFechaRegistro(rs.getDate("fecha_registro")); // Cambiado a getDate
            }

        } catch (SQLException e) {
            System.out.println("Error al validar usuario: " + e.getMessage());
        }
        return usuario;
    }

    // Método para registrar nuevo empleado
    public boolean registrarEmpleado(Usuario empleado) {
        String sql = "INSERT INTO usuario (user, password, rol) VALUES (?, ?, 'Empleado')";
        
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, empleado.getUser());
            ps.setString(2, empleado.getPassword());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al registrar empleado: " + e.getMessage());
            return false;
        }
    }

    // Método para listar todos los empleados
    public List<Usuario> listarEmpleados() {
        List<Usuario> empleados = new ArrayList<>();
        String sql = "SELECT * FROM usuario WHERE rol = 'Empleado'";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setUser(rs.getString("user"));
                usuario.setPassword(rs.getString("password"));
                usuario.setRol(rs.getString("rol"));
                usuario.setFechaRegistro(rs.getDate("fecha_registro"));
                empleados.add(usuario);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar empleados: " + e.getMessage());
        }
        return empleados;
    }

    // Método para verificar si un usuario ya existe
    public boolean existeUsuario(String user) {
        String sql = "SELECT COUNT(*) FROM usuario WHERE user = ?";
        
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, user);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar usuario: " + e.getMessage());
        }
        return false;
    }
}