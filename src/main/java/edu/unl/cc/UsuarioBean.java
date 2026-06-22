package edu.unl.cc;

import jakarta.inject.Named;
import jakarta.enterprise.context.RequestScoped;

@Named("usuarioBean")
@RequestScoped
public class UsuarioBean {
    private String nombre;
    private Integer edad;
    private String mensaje;

    // Método que se ejecutará al dar clic al botón
    public void registrar() {
        this.mensaje = "¡Registro exitoso para " + nombre + "!";
    }

    //Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}

