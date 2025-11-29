package com.university.tesis.model;

import java.util.*;

/**
 * Clase abstracta que representa una Tesis
 * Contiene los datos comunes a todas las tesis
 */
public abstract class Tesis {
    private String titulo;
    private Persona autor;
    private List<Persona> tutores;
    private List<Persona> consultantes;
    // Mapa: mes (1-6 para semestre) -> horas trabajadas
    private Map<Integer, Double> horasPorMes;

    public Tesis(String titulo, Persona autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.tutores = new ArrayList<>();
        this.consultantes = new ArrayList<>();
        this.horasPorMes = new HashMap<>();
        // Inicializar meses del semestre (1 al 6)
        for (int i = 1; i <= 6; i++) {
            horasPorMes.put(i, 0.0);
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Persona getAutor() {
        return autor;
    }

    public void setAutor(Persona autor) {
        this.autor = autor;
    }

    public List<Persona> getTutores() {
        return new ArrayList<>(tutores);
    }

    public void agregarTutor(Persona tutor) {
        tutores.add(tutor);
    }

    public List<Persona> getConsultantes() {
        return new ArrayList<>(consultantes);
    }

    public void agregarConsultante(Persona consultante) {
        consultantes.add(consultante);
    }

    public Map<Integer, Double> getHorasPorMes() {
        return new HashMap<>(horasPorMes);
    }

    public void registrarHoras(int mes, double horas) {
        if (mes >= 1 && mes <= 6) {
            horasPorMes.put(mes, horas);
        }
    }

    /**
     * Calcula el promedio de horas trabajadas en el semestre
     */
    public double calcularPromedioHoras() {
        double total = horasPorMes.values().stream().mapToDouble(Double::doubleValue).sum();
        return total / 6.0;
    }

    /**
     * Calcula el total de horas trabajadas en el semestre
     */
    public double calcularTotalHoras() {
        return horasPorMes.values().stream().mapToDouble(Double::doubleValue).sum();
    }

    /**
     * Calcula el índice de asesoría base (promedio * 0.1)
     */
    public double calcularIndiceAsesoriaBase() {
        return calcularPromedioHoras() * 0.1;
    }

    /**
     * Calcula el índice de asesoría total (incluye bonificación específica por tipo)
     */
    public abstract double calcularIndiceAsesoria();

    @Override
    public String toString() {
        return titulo + " (" + autor.getNombre() + ")";
    }
}
