package jsg.modelo;

import java.util.Date;

public class Usuario {
    private int idUsuario;
    private String user;
    private String password;
    private String rol;
    private Date fechaRegistro; 


    public Usuario() {}

    public Usuario(int idUsuario, String user, String password, String rol, Date fechaRegistro) {
        this.idUsuario = idUsuario;
        this.user = user;
        this.password = password;
        this.rol = rol;
        this.fechaRegistro = fechaRegistro;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }



    @Override
    public String toString() {
        return "Usuario{" + "idUsuario=" + idUsuario + ", user='" + user + '\'' + 
               ", rol='" + rol + '\'' + ", fechaRegistro=" + fechaRegistro + '}';
    }
}