package com.university.tesis.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una Facultad de la Universidad
 */
public class Facultad {
    private String nombre;
    private String universidad;
    private Persona decano;
    private List<Tesis> tesis;

    public Facultad(String nombre, String universidad, Persona decano) {
        this.nombre = nombre;
        this.universidad = universidad;
        this.decano = decano;
        this.tesis = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUniversidad() {
        return universidad;
    }

    public void setUniversidad(String universidad) {
        this.universidad = universidad;
    }

    public Persona getDecano() {
        return decano;
    }

    public void setDecano(Persona decano) {
        this.decano = decano;
    }

    public List<Tesis> getTesis() {
        return tesis;
    }

    public void agregarTesis(Tesis t) {
        tesis.add(t);
    }

    @Override
    public String toString() {
        return nombre + " (" + universidad + ")";
    }
}
