package jsg.controlador;

import jsg.dao.TareaDAO;
import jsg.dao.UsuarioDAO;
import jsg.modelo.Tarea;
import jsg.modelo.Usuario;
import java.util.List;

public class TareaController {
    private TareaDAO tareaDAO;
    private UsuarioDAO usuarioDAO;

    public TareaController() {
        this.tareaDAO = new TareaDAO();
        this.usuarioDAO = new UsuarioDAO();
    }

  
    public boolean asignarTarea(String titulo, String descripcion, int idEmpleado) {
        Tarea tarea = new Tarea();
        tarea.setTitulo(titulo);
        tarea.setDescripcion(descripcion);
        tarea.setIdEmpleado(idEmpleado);
        
        return tareaDAO.asignarTarea(tarea);
    }

   
    public List<Usuario> obtenerEmpleadosParaAsignar() {
        return usuarioDAO.listarEmpleados();
    }

  
    public List<Tarea> obtenerTareasPorEmpleado(int idEmpleado) {
        return tareaDAO.obtenerTareasPorEmpleado(idEmpleado);
    }


    public boolean completarTarea(int idTarea, String comentario) {
        return tareaDAO.completarTarea(idTarea, comentario);
    }

 
    public List<Tarea> obtenerTodasLasTareas() {
        return tareaDAO.obtenerTodasLasTareas();
    }

  
    public Tarea obtenerTareaPorId(int idTarea) {

        return null;
    }
}