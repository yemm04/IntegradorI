package jsg.modelo;

import java.util.Date;

public class Tarea {
    private int idTarea;
    private String titulo;
    private String descripcion;
    private String estado; 
    private String comentario;
    private Date fechaAsignacion;
    private int idEmpleado;


    public Tarea() {}

    public Tarea(int idTarea, String titulo, String descripcion, String estado, 
                 String comentario, Date fechaAsignacion, int idEmpleado) {
        this.idTarea = idTarea;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.comentario = comentario;
        this.fechaAsignacion = fechaAsignacion;
        this.idEmpleado = idEmpleado;
    }

    public int getIdTarea() {
        return idTarea;
    }

    public void setIdTarea(int idTarea) {
        this.idTarea = idTarea;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Date getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(Date fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

  

}