package com.university.tesis.model;

import java.util.*;

/**
 * Representa una Tesis de Investigación
 * Contiene métodos empleados, campo de aplicación y nivel de aplicabilidad
 */
public class Investigacion extends Tesis {
    private Set<MetodoInvestigacion> metodosEmpleados;
    private Set<CampoAplicacion> camposAplicacion;
    private double porcentajeAplicabilidad; // 0-100

    public enum MetodoInvestigacion {
        ANALITICO("Analítico"),
        DOCUMENTAL("Documental"),
        ESTADISTICO("Estadístico"),
        EXPERIMENTAL("Experimental"),
        MIXTO("Mixto");

        private final String descripcion;

        MetodoInvestigacion(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public enum CampoAplicacion {
        SALUD("Salud"),
        DEPORTE("Deporte"),
        ARTE("Arte"),
        TECNOLOGIA("Tecnología"),
        EDUCACION("Educación"),
        ECONOMIA("Economía"),
        OTRO("Otro");

        private final String descripcion;

        CampoAplicacion(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public Investigacion(String titulo, Persona autor, double porcentajeAplicabilidad) {
        super(titulo, autor);
        this.metodosEmpleados = new HashSet<>();
        this.camposAplicacion = new HashSet<>();
        setPorcentajeAplicabilidad(porcentajeAplicabilidad);
    }

    public Set<MetodoInvestigacion> getMetodosEmpleados() {
        return new HashSet<>(metodosEmpleados);
    }

    public void agregarMetodo(MetodoInvestigacion metodo) {
        metodosEmpleados.add(metodo);
    }

    public Set<CampoAplicacion> getCamposAplicacion() {
        return new HashSet<>(camposAplicacion);
    }

    public void agregarCampoAplicacion(CampoAplicacion campo) {
        camposAplicacion.add(campo);
    }

    public double getPorcentajeAplicabilidad() {
        return porcentajeAplicabilidad;
    }

    public void setPorcentajeAplicabilidad(double porcentajeAplicabilidad) {
        this.porcentajeAplicabilidad = Math.max(0, Math.min(100, porcentajeAplicabilidad));
    }

    /**
     * Para tesis de investigación:
     * índice = (promedio * 0.1) + (promedio * 0.05)
     */
    @Override
    public double calcularIndiceAsesoria() {
        double indiceBase = calcularIndiceAsesoriaBase();
        // Adiciona 0.05 del promedio de horas
        indiceBase += calcularPromedioHoras() * 0.05;
        return indiceBase;
    }
}
