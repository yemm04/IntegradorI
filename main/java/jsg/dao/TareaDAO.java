package jsg.dao;

import jsg.modelo.ConexionBD;
import jsg.modelo.Tarea;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TareaDAO {

    private Connection conexion;

    public TareaDAO() {
        conexion = ConexionBD.getInstancia();
    }

    // Método para asignar una nueva tarea
    public boolean asignarTarea(Tarea tarea) {
        String sql = "INSERT INTO tarea (titulo, descripcion, estado, fecha_asignacion, id_empleado) VALUES (?, ?, 'Pendiente', NOW(), ?)";
        
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, tarea.getTitulo());
            ps.setString(2, tarea.getDescripcion());
            ps.setInt(3, tarea.getIdEmpleado());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al asignar tarea: " + e.getMessage());
            return false;
        }
    }

    // Método para obtener tareas de un empleado específico
    public List<Tarea> obtenerTareasPorEmpleado(int idEmpleado) {
        List<Tarea> tareas = new ArrayList<>();
        String sql = "SELECT * FROM tarea WHERE id_empleado = ? ORDER BY fecha_asignacion DESC";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idEmpleado);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Tarea tarea = new Tarea();
                tarea.setIdTarea(rs.getInt("id_tarea"));
                tarea.setTitulo(rs.getString("titulo"));
                tarea.setDescripcion(rs.getString("descripcion"));
                tarea.setEstado(rs.getString("estado"));
                tarea.setComentario(rs.getString("comentario"));
                tarea.setFechaAsignacion(rs.getDate("fecha_asignacion"));
                tarea.setIdEmpleado(rs.getInt("id_empleado"));
                tareas.add(tarea);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener tareas del empleado: " + e.getMessage());
        }
        return tareas;
    }

    // Método para que un empleado complete una tarea
    public boolean completarTarea(int idTarea, String comentario) {
        String sql = "UPDATE tarea SET estado = 'Completada', comentario = ? WHERE id_tarea = ?";
        
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, comentario);
            ps.setInt(2, idTarea);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al completar tarea: " + e.getMessage());
            return false;
        }
    }

    // Método para obtener todas las tareas (para supervisor)
    public List<Tarea> obtenerTodasLasTareas() {
        List<Tarea> tareas = new ArrayList<>();
        String sql = "SELECT t.*, u.user as nombre_empleado FROM tarea t " +
                    "JOIN usuario u ON t.id_empleado = u.id_usuario " +
                    "ORDER BY t.fecha_asignacion DESC";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Tarea tarea = new Tarea();
                tarea.setIdTarea(rs.getInt("id_tarea"));
                tarea.setTitulo(rs.getString("titulo"));
                tarea.setDescripcion(rs.getString("descripcion"));
                tarea.setEstado(rs.getString("estado"));
                tarea.setComentario(rs.getString("comentario"));
                tarea.setFechaAsignacion(rs.getDate("fecha_asignacion"));
                tarea.setIdEmpleado(rs.getInt("id_empleado"));
                tareas.add(tarea);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener todas las tareas: " + e.getMessage());
        }
        return tareas;
    }
}