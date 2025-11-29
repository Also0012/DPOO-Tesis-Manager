# Sistema de Gestión de Tesis - Facultad

Un sistema Java + JavaFX para gestionar tesis de una facultad universitaria, con cálculo automático de índices de asesoría y generación de reportes.

> **⚡ NUEVO**: Ya puedes ejecutar la aplicación **sin instalar Java**. Ve a [Instalación Rápida](#instalaci%C3%B3n-r%C3%A1pida) abajo.

## Características

- **Gestión de Facultad**: Registro de facultad, universidad, decano
- **Registro de Tesis**: Dos tipos de tesis:
  - **Tesis de Gestión de Información**: Clasificadas en informáticas o no, con nivel de aplicación (operativo, conocimiento, administrativo, estratégico)
  - **Tesis de Investigación**: Con métodos empleados, campos de aplicación y porcentaje de aplicabilidad
- **Registro de Personas**: Autores, tutores, consultantes
- **Registro de Horas**: Horas trabajadas con tutores/consultantes por mes (semestre = 6 meses)
- **Cálculo Automático de Índices de Asesoría**:
  - Base: promedio de horas × 0.1
  - Gestión No Informática: +promedio × 0.02
  - Investigación: +promedio × 0.05
- **Reportes**:
  - Total de horas trabajadas con tutores de tesis de investigación
  - Listado de tesis de gestión de información ordenadas por menor índice de asesoría

## Requisitos

- Java 17 o superior (solo si quieres compilar; **NO requerido para ejecutar**)
- Maven 3.8+ (solo si quieres compilar; [instalar aquí](https://maven.apache.org/download.cgi) o con `winget install Apache.Maven`)
- Windows, Linux o macOS

## 🚀 Instalación Rápida (Recomendado)

### Windows: Ejecutable Portátil (Sin Java)

1. **Descarga** la carpeta `TesisManager` desde `dist/TesisManager` (o crea una compilando con `mvn package`).
2. **Copia** la carpeta a donde desees (Escritorio, Documentos, etc.).
3. **Ejecuta** `TesisManager.exe` dentro de la carpeta.
4. **¡Listo!** La aplicación se abre sin necesidad de Java instalado.

Para más detalles, consulta **[INSTALACION.md](INSTALACION.md)**.

## Instalación y Configuración (Para Desarrolladores)

### Verificar requisitos previos (Windows PowerShell)

```powershell
java -version
javac -version
mvn -v
```

Si alguno falta, consulta [Guía de Instalación](INSTALACION.md).

### Compilar y testear

```powershell
cd 'f:\ALE\LUEGO\DPOO PF'
mvn clean compile
mvn test
```

## Ejecución

### Ejecutar la aplicación JavaFX (Windows)

**Opción 1: Usando el script bat (recomendado)**
```powershell
cd 'f:\ALE\LUEGO\DPOO PF'
.\run.bat
```

**Opción 2: Comando directo (PowerShell)**
```powershell
cd 'f:\ALE\LUEGO\DPOO PF'
mvn javafx:run
```

> **Nota**: El primer comando compilará e instalará las dependencias (puede tomar varios minutos la primera vez).

### Ejecutar la aplicación (Linux/macOS)

**Con script (si está disponible)**:
```bash
cd /path/to/DPOO\ PF
chmod +x run.sh
./run.sh
```

**O directamente**:
```bash
cd /path/to/DPOO\ PF
mvn javafx:run
```

## Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/university/tesis/
│   │   ├── Main.java                      # Punto de entrada de la aplicación
│   │   ├── model/
│   │   │   ├── Persona.java              # Modelo base para personas
│   │   │   ├── Facultad.java             # Modelo de facultad
│   │   │   ├── Tesis.java                # Clase abstracta base
│   │   │   ├── GestionInformacion.java   # Tesis de gestión de información
│   │   │   └── Investigacion.java        # Tesis de investigación
│   │   ├── service/
│   │   │   └── FacultadService.java      # Servicios de negocio
│   │   ├── ui/
│   │   │   ├── MainController.java       # Controlador principal
│   │   │   └── (más controladores)
│   │   └── util/
│   │       └── (utilidades)
│   └── resources/com/university/tesis/ui/
│       ├── main.fxml                      # Interfaz principal
│       └── (más vistas FXML)
└── test/
    └── java/com/university/tesis/
        └── TesisCalculoTest.java         # Tests unitarios
```

## Cálculo del Índice de Asesoría

### Fórmula General
```
Índice Base = Promedio de Horas × 0.1
```

### Gestión de Información
- **Informática**: `Índice = Índice Base`
- **No Informática**: `Índice = Índice Base + (Promedio × 0.02)`

### Investigación
```
Índice = Índice Base + (Promedio × 0.05)
```

## Tests

Se incluyen tests unitarios que validan:
- Cálculo correcto del índice de asesoría para ambos tipos de tesis
- Cálculo del promedio y total de horas
- Total de horas para tesis de investigación
- Ordenamiento de tesis por índice de asesoría

Ejecuta los tests con:
```powershell
mvn test
```

## Solución de Problemas

### Error: "Unable to find javafx-maven-plugin"
- Asegúrate de tener Maven 3.8+
- Ejecuta: `mvn clean install`

### Error al ejecutar: "No JavaFX runtime found"
- Verifica que Java 17 o superior esté instalado
- Ejecuta: `mvn javafx:run --debug` para más información

### La ventana JavaFX no se abre
- En Windows, asegúrate de tener los permisos necesarios
- Prueba ejecutar desde PowerShell como administrador

## Funcionalidades Futuras

- [ ] Interfaz completa para agregar facultades
- [ ] Diálogos para crear tesis y registrar horas
- [ ] Persistencia de datos (base de datos)
- [ ] Exportación de reportes a PDF/Excel
- [ ] Validación avanzada de formularios
- [ ] Gráficos estadísticos

## Autor

Desarrollado para el curso de DPOO (Desarrollo y Programación Orientado a Objetos)

## Licencia

MIT License - Libre para uso educativo y personal
