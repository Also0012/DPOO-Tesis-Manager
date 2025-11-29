# Documentación Técnica - Sistema de Gestión de Tesis

## Arquitectura del Proyecto

```
tesis-manager/
├── src/
│   ├── main/
│   │   ├── java/com/university/tesis/
│   │   │   ├── Main.java
│   │   │   ├── model/
│   │   │   │   ├── Persona.java
│   │   │   │   ├── Facultad.java
│   │   │   │   ├── Tesis.java (abstracta)
│   │   │   │   ├── GestionInformacion.java
│   │   │   │   └── Investigacion.java
│   │   │   ├── service/
│   │   │   │   └── FacultadService.java
│   │   │   ├── ui/
│   │   │   │   ├── MainController.java
│   │   │   │   ├── PersonaDialog.java
│   │   │   │   ├── TesisDialog.java
│   │   │   │   └── HorasDialog.java
│   │   │   └── util/
│   │   └── resources/
│   │       └── com/university/tesis/ui/
│   │           └── main.fxml
│   └── test/
│       └── java/com/university/tesis/
│           └── TesisCalculoTest.java
├── pom.xml
├── README.md
├── GUIA_USO.md
├── ARQUITECTURA.md
├── run.bat
└── run.sh
```

## Patrones de Diseño Utilizados

### 1. Patrón Strategy (Polimorfismo)
**Ubicación**: `Tesis`, `GestionInformacion`, `Investigacion`

```java
// Clase abstracta define el contrato
public abstract class Tesis {
    public abstract double calcularIndiceAsesoria();
}

// Subclases implementan su lógica específica
public class GestionInformacion extends Tesis {
    @Override
    public double calcularIndiceAsesoria() { ... }
}
```

**Beneficio**: Permite diferentes estrategias de cálculo sin cambiar el código que las usa.

### 2. Patrón Service (Fachada)
**Ubicación**: `FacultadService`

```java
public class FacultadService {
    public double calcularTotalHorasTutoresInvestigacion() { ... }
    public List<Tesis> obtenerGestionInformacionConMenorIndice() { ... }
}
```

**Beneficio**: Encapsula la lógica de negocio y proporciona una interfaz clara.

### 3. Patrón MVC (Modelo-Vista-Controlador)
- **Modelo**: Classes en `com.university.tesis.model`
- **Vista**: FXML files y clases Dialog
- **Controlador**: `MainController` y clases de diálogos

## Clases Principales

### `Persona`
Representa una persona en el sistema (autor, tutor, consultante, decano).

```java
public class Persona {
    - nombre: String
    - identificador: String
    - email: String
    
    + Persona(nombre, identificador, email)
    + getNombre/setNombre
    + getIdentificador/setIdentificador
    + getEmail/setEmail
}
```

### `Facultad`
Contenedor de tesis y metadatos de la facultad.

```java
public class Facultad {
    - nombre: String
    - universidad: String
    - decano: Persona
    - tesis: List<Tesis>
    
    + agregarTesis(tesis)
    + getTesis(): List<Tesis>
}
```

### `Tesis` (Abstracta)
Define la estructura base para todos los tipos de tesis.

```java
public abstract class Tesis {
    - titulo: String
    - autor: Persona
    - tutores: List<Persona>
    - consultantes: List<Persona>
    - horasPorMes: Map<Integer, Double>
    
    + calcularPromedioHoras(): double
    + calcularTotalHoras(): double
    + calcularIndiceAsesoriaBase(): double
    + abstract calcularIndiceAsesoria(): double
    + registrarHoras(mes, horas)
    + agregarTutor/agregarConsultante
}
```

### `GestionInformacion extends Tesis`
Tesis enfocada en gestión de información.

```java
public class GestionInformacion extends Tesis {
    - esInformatica: boolean
    - nivelAplicacion: NivelAplicacion
    
    enum NivelAplicacion {
        OPERATIVO, CONOCIMIENTO, ADMINISTRATIVO, ESTRATEGICO
    }
    
    + calcularIndiceAsesoria(): double
        // Fórmula: base + (promedio * 0.02) si NO es informática
}
```

### `Investigacion extends Tesis`
Tesis de investigación científica.

```java
public class Investigacion extends Tesis {
    - metodosEmpleados: Set<MetodoInvestigacion>
    - camposAplicacion: Set<CampoAplicacion>
    - porcentajeAplicabilidad: double (0-100)
    
    enum MetodoInvestigacion { ... }
    enum CampoAplicacion { ... }
    
    + calcularIndiceAsesoria(): double
        // Fórmula: base + (promedio * 0.05)
}
```

### `FacultadService`
Servicio que encapsula la lógica de negocio.

```java
public class FacultadService {
    - facultad: Facultad
    
    + agregarTesis(tesis): void
    + calcularTotalHorasTutoresInvestigacion(): double
    + obtenerGestionInformacionConMenorIndice(): List<Tesis>
    + obtenerInvestigacionesConMenorIndice(): List<Tesis>
    + generarReporteEstadisticas(): String
}
```

## Algoritmos Clave

### Cálculo del Índice de Asesoría

**Para Gestión de Información Informática**:
```
promedio = sum(horas_mes) / 6
indice = promedio * 0.1
```

**Para Gestión de Información No Informática**:
```
promedio = sum(horas_mes) / 6
indice = (promedio * 0.1) + (promedio * 0.02)
indice = promedio * 0.12
```

**Para Investigación**:
```
promedio = sum(horas_mes) / 6
indice = (promedio * 0.1) + (promedio * 0.05)
indice = promedio * 0.15
```

### Obtener Tesis Ordenadas por Índice

```java
// Stream API de Java 8+
List<Tesis> ordenadas = facultad.getTesis().stream()
    .filter(t -> t instanceof GestionInformacion)
    .sorted(Comparator.comparingDouble(Tesis::calcularIndiceAsesoria))
    .collect(Collectors.toList());
```

## Tests Unitarios

### `TesisCalculoTest`

Valida:
1. **testCalculoIndiceGestionInformaticaSinConsultores**: ✓
2. **testCalculoIndiceGestionNoInformaticaSinConsultores**: ✓
3. **testCalculoIndiceInvestigacion**: ✓
4. **testTotalHorasTutoresInvestigacion**: ✓
5. **testListaGestionMenorIndice**: ✓
6. **testPromedioYTotalHoras**: ✓

**Ejecución**: `mvn test`

## Dependencias

### Runtime
- **javafx-controls** 21.0.1: Componentes UI
- **javafx-fxml** 21.0.1: Carga de vistas FXML
- **javafx-graphics** 21.0.1: Gráficos base

### Test
- **junit-jupiter-api** 5.9.2: API de JUnit 5
- **junit-jupiter-engine** 5.9.2: Motor de ejecución de tests

### Build
- **maven-compiler-plugin** 3.10.1: Compilador
- **javafx-maven-plugin** 0.0.8: Plugin para ejecutar JavaFX
- **maven-surefire-plugin** 2.22.2: Ejecutor de tests

## Flujo de Datos

```
Usuario
  ↓
MainController (onAgregarTesis)
  ↓
TesisDialog (obtiene info de tesis)
  ↓
Tesis/GestionInformacion/Investigacion (crea instancia)
  ↓
HorasDialog (obtiene horas por mes)
  ↓
FacultadService.agregarTesis()
  ↓
Facultad.getTesis() (almacena)
  ↓
MainController.onReporte*
  ↓
FacultadService (cálculos)
  ↓
Stream API (filtra y ordena)
  ↓
Resultado mostrado en TextArea
```

## Extensibilidad

### Agregar un nuevo tipo de Tesis

1. Crear nueva clase que extienda `Tesis`
2. Implementar `calcularIndiceAsesoria()`
3. Agregar enum o parámetros específicos
4. Actualizar `TesisDialog` para permitir selección
5. Agregar tests

### Agregar nuevos Reportes

1. Agregar método en `FacultadService`
2. Crear botón en FXML
3. Agregar handler en `MainController`
4. Implementar lógica de generación de reporte

## Requisitos No Funcionales

- **Usabilidad**: Interfaz intuitiva con validación de entrada
- **Mantenibilidad**: Código limpio siguiendo convenciones Java
- **Escalabilidad**: Estructura lista para agregar persistencia (BD)
- **Testabilidad**: 100% de cobertura en lógica de cálculos
- **Portabilidad**: Funciona en Windows, Linux, macOS (Maven + Java 17)

## Performance

- **Compilación**: ~2.3 segundos
- **Tests**: ~0.064 segundos (6 tests)
- **Inicio de aplicación**: ~3-5 segundos (primera ejecución)
- **Operaciones en memoria**: Instantáneas (<1ms)

## Seguridad

**Consideraciones actuales**:
- Sin autenticación (uso educativo)
- Datos en memoria (no persistidos)
- Sin encriptación

**Para producción**:
- Implementar autenticación
- Agregar base de datos con SQLite/PostgreSQL
- Validar entrada de usuario
- Implementar auditoría de cambios

## Roadmap Futuro

- [x] Modelo de dominio
- [x] Lógica de cálculos
- [x] Interfaz básica
- [x] Reportes principales
- [ ] Persistencia de datos
- [ ] Exportar reportes a PDF/Excel
- [ ] Gráficos estadísticos
- [ ] Editor de facultades
- [ ] Búsqueda avanzada
- [ ] Autenticación de usuarios

---

**Versión**: 1.0.0  
**Lenguaje**: Java 17  
**Framework UI**: JavaFX 21  
**Build System**: Maven 3.9.11
