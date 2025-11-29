package com.university.tesis;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.university.tesis.model.*;
import com.university.tesis.service.FacultadService;

public class TesisCalculoTest {
    private Persona autor;
    private Persona tutor1;
    private Persona tutor2;
    private Persona consultante;
    private Facultad facultad;
    private FacultadService service;

    @BeforeEach
    public void setUp() {
        autor = new Persona("Ana García", "V-12345678", "ana@uni.edu");
        tutor1 = new Persona("Dr. Carlos López", "V-11111111", "carlos@uni.edu");
        tutor2 = new Persona("Dra. María Rodríguez", "V-22222222", "maria@uni.edu");
        consultante = new Persona("Ing. Pedro Martínez", "V-33333333", "pedro@uni.edu");

        Persona decano = new Persona("Dr. Juan García", "V-99999999", "decano@uni.edu");
        facultad = new Facultad("Ingeniería", "Universidad Test", decano);
        service = new FacultadService(facultad);
    }

    @Test
    public void testCalculoIndiceGestionInformaticaSinConsultores() {
        GestionInformacion tesis = new GestionInformacion(
            "Sistema de Inventario",
            autor,
            true, // es informática
            GestionInformacion.NivelAplicacion.OPERATIVO
        );
        
        tesis.agregarTutor(tutor1);
        tesis.agregarTutor(tutor2);
        
        // Registrar 10 horas cada mes
        for (int mes = 1; mes <= 6; mes++) {
            tesis.registrarHoras(mes, 10.0);
        }
        
        double promedio = tesis.calcularPromedioHoras(); // 10
        double indiceEsperado = promedio * 0.1; // 10 * 0.1 = 1.0
        double indiceObtenido = tesis.calcularIndiceAsesoria();
        
        assertEquals(indiceEsperado, indiceObtenido, 0.001);
    }

    @Test
    public void testCalculoIndiceGestionNoInformaticaSinConsultores() {
        GestionInformacion tesis = new GestionInformacion(
            "Análisis de Procesos",
            autor,
            false, // no es informática
            GestionInformacion.NivelAplicacion.ADMINISTRATIVO
        );
        
        tesis.agregarTutor(tutor1);
        
        // Registrar 10 horas cada mes
        for (int mes = 1; mes <= 6; mes++) {
            tesis.registrarHoras(mes, 10.0);
        }
        
        double promedio = tesis.calcularPromedioHoras(); // 10
        double indiceEsperado = (promedio * 0.1) + (promedio * 0.02); // 10*0.1 + 10*0.02 = 1.2
        double indiceObtenido = tesis.calcularIndiceAsesoria();
        
        assertEquals(indiceEsperado, indiceObtenido, 0.001);
    }

    @Test
    public void testCalculoIndiceInvestigacion() {
        Investigacion tesis = new Investigacion(
            "Impacto del AI en la educación",
            autor,
            75.5
        );
        
        tesis.agregarTutor(tutor1);
        tesis.agregarTutor(tutor2);
        tesis.agregarConsultante(consultante);
        tesis.agregarMetodo(Investigacion.MetodoInvestigacion.ESTADISTICO);
        tesis.agregarCampoAplicacion(Investigacion.CampoAplicacion.EDUCACION);
        
        // Registrar 20 horas cada mes
        for (int mes = 1; mes <= 6; mes++) {
            tesis.registrarHoras(mes, 20.0);
        }
        
        double promedio = tesis.calcularPromedioHoras(); // 20
        double indiceEsperado = (promedio * 0.1) + (promedio * 0.05); // 20*0.1 + 20*0.05 = 3.0
        double indiceObtenido = tesis.calcularIndiceAsesoria();
        
        assertEquals(indiceEsperado, indiceObtenido, 0.001);
    }

    @Test
    public void testTotalHorasTutoresInvestigacion() {
        // Crear dos tesis de investigación
        Investigacion tesis1 = new Investigacion("Investigación 1", autor, 50.0);
        Investigacion tesis2 = new Investigacion("Investigación 2", new Persona("José Pérez", "V-44444444", "jose@uni.edu"), 60.0);
        
        // Tesis 1: 10 horas cada mes = 60 total
        for (int mes = 1; mes <= 6; mes++) {
            tesis1.registrarHoras(mes, 10.0);
        }
        
        // Tesis 2: 15 horas cada mes = 90 total
        for (int mes = 1; mes <= 6; mes++) {
            tesis2.registrarHoras(mes, 15.0);
        }
        
        // Crear también una tesis de gestión (no debe contar)
        GestionInformacion tesis3 = new GestionInformacion(
            "Gestión",
            new Persona("Laura García", "V-55555555", "laura@uni.edu"),
            true,
            GestionInformacion.NivelAplicacion.ESTRATEGICO
        );
        for (int mes = 1; mes <= 6; mes++) {
            tesis3.registrarHoras(mes, 25.0);
        }
        
        service.agregarTesis(tesis1);
        service.agregarTesis(tesis2);
        service.agregarTesis(tesis3);
        
        double totalEsperado = 60.0 + 90.0; // 150
        double totalObtenido = service.calcularTotalHorasTutoresInvestigacion();
        
        assertEquals(totalEsperado, totalObtenido, 0.001);
    }

    @Test
    public void testListaGestionMenorIndice() {
        // Crear tesis de gestión con diferentes índices
        GestionInformacion tesis1 = new GestionInformacion("Gestión 1", autor, true, GestionInformacion.NivelAplicacion.OPERATIVO);
        GestionInformacion tesis2 = new GestionInformacion("Gestión 2", new Persona("B", "V-B", "b@uni.edu"), false, GestionInformacion.NivelAplicacion.ADMINISTRATIVO);
        GestionInformacion tesis3 = new GestionInformacion("Gestión 3", new Persona("C", "V-C", "c@uni.edu"), true, GestionInformacion.NivelAplicacion.ESTRATEGICO);
        
        // Tesis 1: 5 horas cada mes -> índice = 5*0.1 = 0.5
        for (int mes = 1; mes <= 6; mes++) {
            tesis1.registrarHoras(mes, 5.0);
        }
        
        // Tesis 2: 10 horas cada mes -> índice = (10*0.1) + (10*0.02) = 1.2
        for (int mes = 1; mes <= 6; mes++) {
            tesis2.registrarHoras(mes, 10.0);
        }
        
        // Tesis 3: 3 horas cada mes -> índice = 3*0.1 = 0.3
        for (int mes = 1; mes <= 6; mes++) {
            tesis3.registrarHoras(mes, 3.0);
        }
        
        service.agregarTesis(tesis1);
        service.agregarTesis(tesis2);
        service.agregarTesis(tesis3);
        
        var lista = service.obtenerGestionInformacionConMenorIndice();
        
        assertEquals(3, lista.size(), "Debe haber 3 tesis de gestión");
        assertEquals(tesis3.getTitulo(), lista.get(0).getTitulo(), "Primera debe ser Gestión 3 (índice 0.3)");
        assertEquals(tesis1.getTitulo(), lista.get(1).getTitulo(), "Segunda debe ser Gestión 1 (índice 0.5)");
        assertEquals(tesis2.getTitulo(), lista.get(2).getTitulo(), "Tercera debe ser Gestión 2 (índice 1.2)");
    }

    @Test
    public void testPromedioYTotalHoras() {
        Investigacion tesis = new Investigacion("Test Horas", autor, 50.0);
        
        tesis.registrarHoras(1, 10.0);
        tesis.registrarHoras(2, 20.0);
        tesis.registrarHoras(3, 15.0);
        tesis.registrarHoras(4, 25.0);
        tesis.registrarHoras(5, 30.0);
        tesis.registrarHoras(6, 0.0);
        
        double totalEsperado = 100.0;
        double promedioEsperado = 100.0 / 6.0; // ~16.67
        
        assertEquals(totalEsperado, tesis.calcularTotalHoras(), 0.001);
        assertEquals(promedioEsperado, tesis.calcularPromedioHoras(), 0.001);
    }
}
