package com.seguridad.modelo;

/**
 * Clase modelo (POJO) que representa los datos de transferencia del usuario.
 * Contiene los atributos básicos exigidos para la evidencia.
 */
public class Usuario {
    private String usuario;
    private String contrasena;

    // Constructores vacíos requeridos por Spring para mapear el JSON
    public Usuario() {}

    // Getters y Setters
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}