package com.university.tesis.service;

import com.university.tesis.model.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Servicio que gestiona las tesis de una facultad
 * Proporciona operaciones para calcular índices y generar reportes
 */
public class FacultadService {
    private Facultad facultad;

    public FacultadService(Facultad facultad) {
        this.facultad = facultad;
    }

    public Facultad getFacultad() {
        return facultad;
    }

    public void setFacultad(Facultad facultad) {
        this.facultad = facultad;
    }

    /**
     * Agrega una tesis a la facultad
     */
    public void agregarTesis(Tesis tesis) {
        facultad.agregarTesis(tesis);
    }

    /**
     * Calcula el total de horas registradas de trabajo con tutores
     * de las tesis de investigación
     * 
     * @return total de horas
     */
    public double calcularTotalHorasTutoresInvestigacion() {
        return facultad.getTesis().stream()
                .filter(t -> t instanceof Investigacion)
                .mapToDouble(Tesis::calcularTotalHoras)
                .sum();
    }

    /**
     * Obtiene un listado de las tesis de gestión de información
     * ordenadas por índice de asesoría (de menor a mayor)
     * 
     * @return lista de tesis de gestión de información con menor índice
     */
    public List<Tesis> obtenerGestionInformacionConMenorIndice() {
        return facultad.getTesis().stream()
                .filter(t -> t instanceof GestionInformacion)
                .sorted(Comparator.comparingDouble(Tesis::calcularIndiceAsesoria))
                .collect(Collectors.toList());
    }

    /**
     * Obtiene todas las tesis de investigación ordenadas por índice
     */
    public List<Tesis> obtenerInvestigacionesConMenorIndice() {
        return facultad.getTesis().stream()
                .filter(t -> t instanceof Investigacion)
                .sorted(Comparator.comparingDouble(Tesis::calcularIndiceAsesoria))
                .collect(Collectors.toList());
    }

    /**
     * Obtiene todas las tesis ordenadas por índice
     */
    public List<Tesis> obtenerTodasLasTesisConMenorIndice() {
        return facultad.getTesis().stream()
                .sorted(Comparator.comparingDouble(Tesis::calcularIndiceAsesoria))
                .collect(Collectors.toList());
    }

    /**
     * Genera un reporte con estadísticas generales
     */
    public String generarReporteEstadisticas() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORTE DE ESTADÍSTICAS DE TESIS ===\n");
        sb.append("Facultad: ").append(facultad.getNombre()).append("\n");
        sb.append("Universidad: ").append(facultad.getUniversidad()).append("\n");
        sb.append("Decano: ").append(facultad.getDecano().getNombre()).append("\n");
        sb.append("Total de tesis: ").append(facultad.getTesis().size()).append("\n");
        
        long countGestion = facultad.getTesis().stream()
                .filter(t -> t instanceof GestionInformacion).count();
        long countInvestigacion = facultad.getTesis().stream()
                .filter(t -> t instanceof Investigacion).count();
        
        sb.append("Tesis de Gestión de Información: ").append(countGestion).append("\n");
        sb.append("Tesis de Investigación: ").append(countInvestigacion).append("\n");
        
        double totalHorasInvestigacion = calcularTotalHorasTutoresInvestigacion();
        sb.append("Total de horas (tutores investigación): ").append(String.format("%.2f", totalHorasInvestigacion)).append("\n");
        
        return sb.toString();
    }
}
