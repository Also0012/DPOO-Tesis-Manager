# INICIO RÁPIDO - Sistema de Gestión de Tesis

## 🎯 Objetivo

Sistema Java + JavaFX para gestionar tesis de una facultad universitaria con cálculo automático de índices de asesoría.

---

## ✅ Estado Actual

- ✅ **Código**: Compilado y funcional
- ✅ **Tests**: 6/6 pasando (100%)
- ✅ **Documentación**: Completa
- ✅ **UI**: Operativa con datos de prueba

---

## 🚀 Cómo Empezar (5 minutos)

### Paso 1: Abre la Carpeta en VS Code

```powershell
# En PowerShell
code f:\ALE\LUEGO\DPOO PF
```

O simplemente arrastra la carpeta a VS Code.

### Paso 2: Lee la Documentación

En VS Code, abre estos archivos en orden:

1. **INDEX.md** (2 min) - Índice del proyecto
2. **RESUMEN.md** (5 min) - Estado y lo que se hizo
3. **GUIA_USO.md** (10 min) - Cómo usar la aplicación

### Paso 3: Ejecuta la Aplicación

En VS Code, abre la terminal integrada (Ctrl + `) y ejecuta:

```powershell
# Windows
$env:PATH = "C:\maven\maven-3.9.11\bin;$env:PATH"
cd f:\ALE\LUEGO\DPOO PF
mvn javafx:run
```

O simplemente:
```powershell
.\run.bat
```

---

## 📂 Archivos Importantes

| Archivo | Propósito |
|---------|-----------|
| `INDEX.md` | 📍 Empieza aquí - Índice del proyecto |
| `RESUMEN.md` | 📊 Resumen ejecutivo |
| `README.md` | 📖 Instrucciones principales |
| `GUIA_USO.md` | 👤 Manual del usuario |
| `ARQUITECTURA.md` | 🏗️ Documentación técnica |

---

## 🏗️ Estructura del Código

```
src/main/java/com/university/tesis/
├── model/           → Clases de dominio (Tesis, Persona, etc.)
├── service/         → Lógica de negocio (FacultadService)
├── ui/              → Interfaz gráfica (Controladores, Diálogos)
└── Main.java        → Punto de entrada
```

---

## ✨ Lo que la Aplicación Hace

### Funcionalidad 1: Calcular Total de Horas
→ Botón: "Total Horas Tutores (Investigación)"
- Suma todas las horas de tesis de investigación
- Muestra desglose por tesis

### Funcionalidad 2: Listar Gestión por Índice
→ Botón: "Gestión Info (Menor Índice)"
- Muestra tesis de gestión ordenadas de menor a mayor índice
- Calcula índice automáticamente

### Bonus: Agregar Nuevas Tesis
→ Botón: "Agregar Tesis"
- Crea tesis en tiempo real
- Registra horas por mes
- Se agregan a los reportes al instante

---

## 🧪 Tests

Ejecuta los tests con:

```powershell
mvn test
```

**Resultado esperado**: 6/6 tests pasando ✅

---

## 🎨 La Interfaz

```
┌──────────────────────────────────────┐
│  Sistema de Gestión de Tesis         │
│  Facultad: Ingeniería de Sistemas    │
├──────────────────────────────────────┤
│┌─────────────┐ ┌──────────────────┐ │
││ Agregar ... │ │                  │ │
││             │ │   RESULTADOS     │ │
││ Total Horas │ │   DE REPORTES    │ │
││             │ │                  │ │
││ Gestión..   │ │                  │ │
└┴─────────────┘ └──────────────────┘ │
└──────────────────────────────────────┘
```

---

## 📊 Datos de Prueba Precompilados

3 tesis de ejemplo cargadas automáticamente:

1. **"Sistema de Inventario"** - Gestión Informática
2. **"Análisis de Procesos"** - Gestión No Informática  
3. **"Impacto del AI en Educación"** - Investigación

Prueba los botones de reportes para verlos.

---

## 🔧 Requisitos

✅ **Java 17** - Ya instalado (LibericaJDK)  
✅ **Maven 3.9.11** - Ya instalado  
✅ **JavaFX 21** - Descargado automáticamente  

No necesitas instalar nada más.

---

## 📋 Checklist para Demostración

- [ ] Abre VS Code
- [ ] Abre la carpeta del proyecto
- [ ] Lee INDEX.md
- [ ] Ejecuta: `mvn clean compile test`
- [ ] Ejecuta: `mvn javafx:run`
- [ ] Haz clic en "Total Horas Tutores"
- [ ] Haz clic en "Gestión Info (Menor Índice)"
- [ ] Haz clic en "Agregar Tesis" (crear una nueva)
- [ ] Ve a los reportes nuevamente

---

## 🎓 Conceptos Implementados

✅ **Programación Orientada a Objetos**
- Herencia (Tesis → GestionInformacion, Investigacion)
- Polimorfismo (calcularIndiceAsesoria)
- Encapsulación (clases con getters/setters)

✅ **Patrones de Diseño**
- Strategy (diferentes tipos de tesis)
- Service (FacultadService)
- MVC (Modelo-Vista-Controlador)

✅ **Java Moderno**
- Stream API (filtrado y ordenamiento)
- Lambdas
- Collections

✅ **Fórmulas Implementadas**
```
Gestión Informática:
  índice = promedio × 0.1

Gestión No Informática:
  índice = (promedio × 0.1) + (promedio × 0.02)

Investigación:
  índice = (promedio × 0.1) + (promedio × 0.05)
```

---

## 🆘 Si Algo No Funciona

### Error: "mvn command not found"
```powershell
$env:PATH = "C:\maven\maven-3.9.11\bin;$env:PATH"
```

### Error: "JavaFX not found"
```powershell
mvn clean install
```

### Error: "Port already in use"
- Cierra otras aplicaciones que usen el puerto
- Espera 30 segundos y reinicia

### No ves la ventana JavaFX
- Espera a que termine de compilar (primera ejecución tarda ~10 seg)
- Verifica que tengas JavaFX instalado

Más ayuda en: **README.md → Solución de Problemas**

---

## 📞 Documentación

| Tema | Archivo |
|------|---------|
| Índice del proyecto | **INDEX.md** |
| Resumen/Status | **RESUMEN.md** |
| Instrucciones | **README.md** |
| Cómo usar | **GUIA_USO.md** |
| Técnico/Arquitectura | **ARQUITECTURA.md** |

---

## ⏱️ Timeline Esperado

| Acción | Tiempo |
|--------|--------|
| Leer documentación | 5 min |
| Compilar proyecto | 2 min |
| Ejecutar tests | 1 min |
| Abrir aplicación | 5 min |
| Ver reportes | 2 min |
| **TOTAL** | **~15 min** |

---

## 🎉 ¡Listo!

Ahora estás listo para:
- ✅ Explorar el código
- ✅ Ejecutar la aplicación
- ✅ Ver los reportes funcionando
- ✅ Entender la arquitectura
- ✅ Modificar y extender

---

**Proyecto**: Sistema de Gestión de Tesis  
**Lenguaje**: Java 17  
**Framework**: JavaFX 21  
**Build**: Maven 3.9.11  
**Estado**: ✅ Completado  
**Versión**: 1.0.0  

---

**¡Disfruta explorando el proyecto! 🚀**
