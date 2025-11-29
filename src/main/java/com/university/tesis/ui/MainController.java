package com.university.tesis.ui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import com.university.tesis.model.*;
import com.university.tesis.service.FacultadService;
import java.util.List;

public class MainController {
    @FXML private Button btnAgregarFacultad;
    @FXML private Button btnAgregarTesis;
    @FXML private Button btnReporteTutores;
    @FXML private Button btnReporteGestion;
    @FXML private TextArea taResultado;

    private FacultadService facultadService;
    private Facultad facultadActual;

    @FXML
    public void initialize() {
        // Crear facultad por defecto
        Persona decano = new Persona("Dr. Juan García", "V-12345678", "juan@universidad.edu");
        facultadActual = new Facultad("Ingeniería de Sistemas", "Universidad Central", decano);
        facultadService = new FacultadService(facultadActual);
        
        // Agregar datos de prueba
        cargarDatosPrueba();
        
        mostrarMensaje("Sistema de Gestión de Tesis iniciado.\n" +
                      "Facultad: " + facultadActual.getNombre() + "\n" +
                      "Universidad: " + facultadActual.getUniversidad() + "\n" +
                      "Decano: " + decano.getNombre() + "\n\n" +
                      "Se han cargado 3 tesis de prueba para demostración.");
    }

    private void cargarDatosPrueba() {
        // Tesis de Gestión de Información 1
        Persona autor1 = new Persona("Ana García", "V-11111111", "ana@uni.edu");
        Persona tutor1 = new Persona("Dr. Carlos López", "V-22222222", "carlos@uni.edu");
        GestionInformacion tesis1 = new GestionInformacion("Sistema de Inventario", autor1, true, 
                                                           GestionInformacion.NivelAplicacion.OPERATIVO);
        tesis1.agregarTutor(tutor1);
        for (int mes = 1; mes <= 6; mes++) {
            tesis1.registrarHoras(mes, 10.0);
        }
        facultadService.agregarTesis(tesis1);

        // Tesis de Gestión de Información 2
        Persona autor2 = new Persona("Roberto Martín", "V-33333333", "roberto@uni.edu");
        Persona tutor2 = new Persona("Dra. María Rodríguez", "V-44444444", "maria@uni.edu");
        GestionInformacion tesis2 = new GestionInformacion("Análisis de Procesos", autor2, false, 
                                                           GestionInformacion.NivelAplicacion.ADMINISTRATIVO);
        tesis2.agregarTutor(tutor2);
        for (int mes = 1; mes <= 6; mes++) {
            tesis2.registrarHoras(mes, 15.0);
        }
        facultadService.agregarTesis(tesis2);

        // Tesis de Investigación
        Persona autor3 = new Persona("Laura Pérez", "V-55555555", "laura@uni.edu");
        Persona tutor3 = new Persona("Dr. Pedro González", "V-66666666", "pedro@uni.edu");
        Investigacion tesis3 = new Investigacion("Impacto del AI en Educación", autor3, 75.5);
        tesis3.agregarTutor(tutor3);
        tesis3.agregarMetodo(Investigacion.MetodoInvestigacion.ESTADISTICO);
        tesis3.agregarCampoAplicacion(Investigacion.CampoAplicacion.EDUCACION);
        for (int mes = 1; mes <= 6; mes++) {
            tesis3.registrarHoras(mes, 20.0);
        }
        facultadService.agregarTesis(tesis3);
    }

    @FXML
    protected void onAgregarFacultad() {
        mostrarMensaje("Funcionalidad de agregar facultad (próxima versión)");
    }

    @FXML
    protected void onAgregarTesis() {
        TesisDialog dialog = new TesisDialog(null, "Agregar Nueva Tesis");
        dialog.showAndWait();
        if (dialog.isConfirmed()) {
            Tesis tesis = dialog.getTesis();
            facultadService.agregarTesis(tesis);
            
            // Abrir diálogo de horas
            HorasDialog horasDialog = new HorasDialog(null, tesis);
            horasDialog.showAndWait();
            
            mostrarMensaje("Tesis agregada exitosamente:\n" + obtenerDetalleTesis(tesis));
        }
    }

    @FXML
    protected void onReporteTotalHorasTutores() {
        double totalHoras = facultadService.calcularTotalHorasTutoresInvestigacion();
        mostrarMensaje("=== REPORTE: Total Horas Tutores (Tesis de Investigación) ===\n\n" +
                      "Total de horas: " + String.format("%.2f", totalHoras) + "\n\n" +
                      "Detalle de tesis de investigación:\n" +
                      obtenerDetalleInvestigaciones());
    }

    @FXML
    protected void onReporteGestionMenorIndice() {
        List<Tesis> tesis = facultadService.obtenerGestionInformacionConMenorIndice();
        mostrarMensaje("=== REPORTE: Tesis de Gestión de Información (Ordenadas por Índice Menor) ===\n\n" +
                      obtenerDetalleTesisList(tesis));
    }

    private String obtenerDetalleInvestigaciones() {
        List<Tesis> tesis = facultadService.obtenerInvestigacionesConMenorIndice();
        if (tesis.isEmpty()) {
            return "No hay tesis de investigación registradas.";
        }
        StringBuilder sb = new StringBuilder();
        for (Tesis t : tesis) {
            if (t instanceof Investigacion) {
                sb.append("• ").append(t.getTitulo()).append("\n");
                sb.append("  Autor: ").append(t.getAutor().getNombre()).append("\n");
                sb.append("  Total Horas: ").append(String.format("%.2f", t.calcularTotalHoras())).append("\n");
                sb.append("  Promedio Horas: ").append(String.format("%.2f", t.calcularPromedioHoras())).append("\n");
                sb.append("  Índice de Asesoría: ").append(String.format("%.4f", t.calcularIndiceAsesoria())).append("\n\n");
            }
        }
        return sb.toString();
    }

    private String obtenerDetalleTesis(Tesis t) {
        StringBuilder sb = new StringBuilder();
        sb.append("• ").append(t.getTitulo()).append("\n");
        sb.append("  Autor: ").append(t.getAutor().getNombre()).append("\n");
        if (t instanceof GestionInformacion) {
            GestionInformacion gi = (GestionInformacion) t;
            sb.append("  Tipo: ").append(gi.isEsInformatica() ? "Informática" : "No Informática").append("\n");
            sb.append("  Nivel Aplicación: ").append(gi.getNivelAplicacion().getDescripcion()).append("\n");
        }
        sb.append("  Total Horas: ").append(String.format("%.2f", t.calcularTotalHoras())).append("\n");
        sb.append("  Promedio Horas: ").append(String.format("%.2f", t.calcularPromedioHoras())).append("\n");
        sb.append("  Índice de Asesoría: ").append(String.format("%.4f", t.calcularIndiceAsesoria())).append("\n");
        return sb.toString();
    }

    private String obtenerDetalleTesisList(List<Tesis> tesis) {
        if (tesis.isEmpty()) {
            return "No hay tesis de gestión de información registradas.";
        }
        StringBuilder sb = new StringBuilder();
        for (Tesis t : tesis) {
            if (t instanceof GestionInformacion) {
                GestionInformacion gi = (GestionInformacion) t;
                sb.append("• ").append(t.getTitulo()).append("\n");
                sb.append("  Autor: ").append(t.getAutor().getNombre()).append("\n");
                sb.append("  Tipo: ").append(gi.isEsInformatica() ? "Informática" : "No Informática").append("\n");
                sb.append("  Nivel Aplicación: ").append(gi.getNivelAplicacion().getDescripcion()).append("\n");
                sb.append("  Total Horas: ").append(String.format("%.2f", t.calcularTotalHoras())).append("\n");
                sb.append("  Promedio Horas: ").append(String.format("%.2f", t.calcularPromedioHoras())).append("\n");
                sb.append("  Índice de Asesoría: ").append(String.format("%.4f", t.calcularIndiceAsesoria())).append("\n\n");
            }
        }
        return sb.toString();
    }

    private void mostrarMensaje(String mensaje) {
        taResultado.setText(mensaje);
    }
}

