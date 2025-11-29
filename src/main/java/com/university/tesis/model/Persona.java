package com.university.tesis.model;

/**
 * Representa una persona en el sistema (Autor, Tutor, Consultante, Decano)
 */
public class Persona {
    private String nombre;
    private String identificador;
    private String email;

    public Persona(String nombre, String identificador, String email) {
        this.nombre = nombre;
        this.identificador = identificador;
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return nombre + " (" + identificador + ")";
    }
}
