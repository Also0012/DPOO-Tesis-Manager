package com.university.tesis.model;

/**
 * Representa una Tesis de Gestión de Información
 * Puede ser informática o no, y tiene un nivel de aplicación en la organización
 */
public class GestionInformacion extends Tesis {
    private boolean esInformatica;
    private NivelAplicacion nivelAplicacion;

    public enum NivelAplicacion {
        OPERATIVO("Operativo"),
        CONOCIMIENTO("Conocimiento"),
        ADMINISTRATIVO("Administrativo"),
        ESTRATEGICO("Estratégico");

        private final String descripcion;

        NivelAplicacion(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public GestionInformacion(String titulo, Persona autor, boolean esInformatica, 
                             NivelAplicacion nivelAplicacion) {
        super(titulo, autor);
        this.esInformatica = esInformatica;
        this.nivelAplicacion = nivelAplicacion;
    }

    public boolean isEsInformatica() {
        return esInformatica;
    }

    public void setEsInformatica(boolean esInformatica) {
        this.esInformatica = esInformatica;
    }

    public NivelAplicacion getNivelAplicacion() {
        return nivelAplicacion;
    }

    public void setNivelAplicacion(NivelAplicacion nivelAplicacion) {
        this.nivelAplicacion = nivelAplicacion;
    }

    /**
     * Para tesis de gestión de información:
     * índice = (promedio * 0.1) + (promedio * 0.02) si NO es informática
     * índice = (promedio * 0.1) si es informática
     */
    @Override
    public double calcularIndiceAsesoria() {
        double indiceBase = calcularIndiceAsesoriaBase();
        if (!esInformatica) {
            // Adiciona 0.02 del promedio de horas (no 0.02% sino 0.02 * promedio)
            indiceBase += calcularPromedioHoras() * 0.02;
        }
        return indiceBase;
    }
}
