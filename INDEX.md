# Índice de Archivos del Proyecto

## 📋 Documentación (Lectura recomendada en este orden)

1. **[RESUMEN.md](RESUMEN.md)** ← **EMPEZAR AQUÍ**
   - Resumen ejecutivo del proyecto
   - Lo que se implementó
   - Estadísticas del proyecto
   - Estado final

2. **[README.md](README.md)**
   - Descripción del proyecto
   - Características principales
   - Instalación y configuración
   - Ejecución de la aplicación
   - Solución de problemas

3. **[GUIA_USO.md](GUIA_USO.md)**
   - Manual completo del usuario
   - Interfaz principal
   - Funcionalidades paso a paso
   - Ejemplos de uso
   - Cálculos explicados

4. **[ARQUITECTURA.md](ARQUITECTURA.md)**
   - Documentación técnica detallada
   - Patrones de diseño
   - Clases principales
   - Algoritmos clave
   - Tests y coverage

---

## 📁 Estructura del Proyecto

```
f:\ALE\LUEGO\DPOO PF/
│
├── 📄 Documentación
│   ├── README.md              (Instrucciones principales)
│   ├── GUIA_USO.md            (Manual de usuario)
│   ├── ARQUITECTURA.md        (Documentación técnica)
│   ├── RESUMEN.md             (Resumen ejecutivo)
│   └── INDEX.md               (Este archivo)
│
├── 🛠️ Configuración
│   ├── pom.xml                (Configuración Maven)
│   ├── .gitignore             (Git ignore patterns)
│   └── .github/
│       └── copilot-instructions.md
│
├── 🚀 Scripts
│   ├── run.bat                (Ejecutar en Windows)
│   └── run.sh                 (Ejecutar en Linux/Mac)
│
├── 📦 Código Fuente (src/main/java/)
│   └── com/university/tesis/
│       ├── Main.java                    (Punto de entrada)
│       │
│       ├── model/                       (Modelo de Dominio)
│       │   ├── Persona.java             (Personas del sistema)
│       │   ├── Facultad.java            (Facultad/Contenedor)
│       │   ├── Tesis.java               (Clase abstracta base)
│       │   ├── GestionInformacion.java  (Tipo de tesis 1)
│       │   └── Investigacion.java       (Tipo de tesis 2)
│       │
│       ├── service/                     (Servicios de Negocio)
│       │   └── FacultadService.java     (Lógica principal)
│       │
│       └── ui/                          (Interfaz Gráfica)
│           ├── MainController.java      (Controlador principal)
│           ├── PersonaDialog.java       (Diálogo personas)
│           ├── TesisDialog.java         (Diálogo tesis)
│           └── HorasDialog.java         (Diálogo horas)
│
├── 🎨 Recursos (src/main/resources/)
│   └── com/university/tesis/ui/
│       └── main.fxml                    (Interfaz principal FXML)
│
├── ✅ Tests (src/test/java/)
│   └── com/university/tesis/
│       └── TesisCalculoTest.java        (Tests unitarios - 6 tests)
│
└── 📦 Build
    └── target/                          (Artefactos compilados)
        ├── classes/                     (Bytecode compilado)
        └── test-classes/                (Tests compilados)
```

---

## 🗂️ Descripción de Archivos Clave

### Documentación

| Archivo | Propósito | Lectura |
|---------|-----------|---------|
| `README.md` | Guía de inicio rápido | 5 min |
| `GUIA_USO.md` | Manual completo del usuario | 15 min |
| `ARQUITECTURA.md` | Documentación técnica | 20 min |
| `RESUMEN.md` | Estado del proyecto | 5 min |

### Código Fuente - Modelo

| Archivo | Clases | Propósito |
|---------|--------|-----------|
| `Persona.java` | `Persona` | Autores, tutores, decanos |
| `Facultad.java` | `Facultad` | Contenedor principal |
| `Tesis.java` | `Tesis` (abstracta) | Clase base con lógica común |
| `GestionInformacion.java` | `GestionInformacion` | Tesis de gestión (informática/no) |
| `Investigacion.java` | `Investigacion`, enums | Tesis de investigación |

### Código Fuente - Servicios

| Archivo | Métodos Principales | Propósito |
|---------|-------------------|-----------|
| `FacultadService.java` | `calcularTotalHorasTutoresInvestigacion()` | Calcular total horas |
| | `obtenerGestionInformacionConMenorIndice()` | Listar gestión ordenada |
| | `agregarTesis()` | Agregar tesis |

### Código Fuente - UI

| Archivo | Componentes | Propósito |
|---------|-----------|-----------|
| `MainController.java` | Controlador principal | Lógica de presentación |
| `TesisDialog.java` | Dialog modal | Crear nuevas tesis |
| `PersonaDialog.java` | Dialog modal | Crear personas |
| `HorasDialog.java` | Dialog modal | Registrar horas |
| `main.fxml` | BorderPane + componentes | Interfaz principal |

### Tests

| Archivo | Tests | Coverage |
|---------|-------|----------|
| `TesisCalculoTest.java` | 6 tests | Modelo y cálculos |

---

## 🚀 Inicio Rápido

### 1. Ver Estado del Proyecto
```bash
# Abre RESUMEN.md en cualquier editor
cat RESUMEN.md
```

### 2. Compilar
```powershell
$env:PATH = "C:\maven\maven-3.9.11\bin;$env:PATH"
mvn clean compile
```

### 3. Ejecutar Tests
```powershell
mvn test
```

### 4. Ejecutar Aplicación
```powershell
# Windows
.\run.bat

# Linux/Mac
./run.sh

# O manual
mvn javafx:run
```

---

## 📊 Estadísticas del Proyecto

| Métrica | Valor |
|---------|-------|
| **Archivos Java** | 11 |
| **Tests** | 6 |
| **Líneas de código** | ~1,200 |
| **Tests exitosos** | 6/6 (100%) |
| **Documentación** | 4 archivos |
| **Tiempo compilación** | ~2.3 seg |
| **Dependencias** | 5 (JavaFX + JUnit) |

---

## ✨ Características Implementadas

✅ Modelo de dominio completo  
✅ Cálculo automático de índices  
✅ Registro de horas por mes  
✅ Reportes filtrados y ordenados  
✅ Interfaz gráfica interactiva  
✅ Diálogos modales  
✅ Tests unitarios  
✅ Validación de entrada  
✅ Datos de prueba  
✅ Scripts de inicio  
✅ Documentación completa  

---

## 🔧 Tecnologías

- **Java 17**: Lenguaje de programación
- **JavaFX 21**: Framework UI
- **Maven 3.9.11**: Build automation
- **JUnit 5**: Framework de testing
- **Stream API**: Procesamiento de datos

---

## 📖 Cómo Navegar la Documentación

### Para **Usuarios**:
1. Empieza con [GUIA_USO.md](GUIA_USO.md)
2. Consulta ejemplos prácticos

### Para **Desarrolladores**:
1. Lee [ARQUITECTURA.md](ARQUITECTURA.md)
2. Revisa el código en `src/main/java/`
3. Ejecuta tests: `mvn test`

### Para **Gestión/Status**:
1. Ve [RESUMEN.md](RESUMEN.md)
2. Chequea [README.md](README.md)

---

## 🎯 Próximos Pasos

Después de compilar y ejecutar:

1. **Ver Datos de Prueba**: Botón "Total Horas Tutores"
2. **Crear Nueva Tesis**: Botón "Agregar Tesis"
3. **Generar Reportes**: Botones de reportes
4. **Explorar Código**: Archivos en `src/main/java/`
5. **Ejecutar Tests**: `mvn test`

---

## 📞 Soporte

- **Error de compilación**: Ver [README.md#Solución de Problemas](README.md#solución-de-problemas)
- **Cómo usar la app**: Ver [GUIA_USO.md](GUIA_USO.md)
- **Arquitectura técnica**: Ver [ARQUITECTURA.md](ARQUITECTURA.md)
- **Estado general**: Ver [RESUMEN.md](RESUMEN.md)

---

**Versión**: 1.0.0  
**Última actualización**: Noviembre 2025  
**Estado**: ✅ Completado y Funcional
