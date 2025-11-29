# Guía de Usuario - Sistema de Gestión de Tesis

## Tabla de Contenidos
1. [Inicio Rápido](#inicio-rápido)
2. [Interfaz Principal](#interfaz-principal)
3. [Funcionalidades](#funcionalidades)
4. [Ejemplos de Uso](#ejemplos-de-uso)
5. [Solución de Problemas](#solución-de-problemas)

## Inicio Rápido

### Windows
1. Abre PowerShell
2. Navega a la carpeta del proyecto: `cd f:\ALE\LUEGO\DPOO PF`
3. Ejecuta: `.\run.bat`
4. La aplicación se abrirá en segundos

### Linux/macOS
1. Abre terminal
2. Navega a la carpeta del proyecto
3. Ejecuta: `./run.sh`
4. La aplicación se abrirá

## Interfaz Principal

La ventana principal contiene:

- **Encabezado (Azul oscuro)**: Título del sistema y nombre de la facultad
- **Menú Izquierdo (Azul oscuro)**: Botones para operaciones principales
- **Área Central (Blanco)**: Resultados de reportes y operaciones

### Botones Disponibles

| Botón | Función |
|-------|---------|
| Agregar Facultad | Agregar una nueva facultad al sistema |
| Agregar Tesis | Crear una nueva tesis |
| Total Horas Tutores (Investigación) | Ver total de horas de tutorías para tesis de investigación |
| Gestión Info (Menor Índice) | Ver tesis de gestión ordenadas por índice ascendente |

## Funcionalidades

### 1. Agregar una Tesis

1. Haz clic en el botón "Agregar Tesis"
2. Se abrirá un diálogo con campos a completar:
   - **Tipo de Tesis**: Elige entre "Gestión de Información" o "Investigación"
   - **Título**: Nombre de la tesis
   - **Autor**: Nombre del estudiante

#### Si es Gestión de Información:
- **¿Es informática?**: Marca si es de informática o no
- **Nivel de Aplicación**: Operativo, Conocimiento, Administrativo o Estratégico

#### Si es Investigación:
- **Métodos**: Especifica los métodos usados (Analítico, Estadístico, etc.)
- **Campos de Aplicación**: Áreas de aplicación (Salud, Deporte, Educación, etc.)
- **% Aplicabilidad**: Porcentaje de aplicabilidad (0-100)

3. Haz clic en "Crear Tesis"
4. Se abrirá un segundo diálogo para registrar las horas trabajadas

### 2. Registrar Horas de Trabajo

Después de crear una tesis, aparecerá el diálogo de horas:

1. Para cada mes del semestre (Enero a Junio), ingresa las horas trabajadas
2. Usa los botones +/- o escribe directamente
3. Haz clic en "Guardar"

### 3. Ver Reportes

#### Reporte: Total Horas Tutores (Investigación)
- Muestra el total de horas trabajadas con tutores en todas las tesis de investigación
- Desglosa por cada tesis con:
  - Nombre y autor
  - Total de horas
  - Promedio mensual
  - Índice de asesoría

#### Reporte: Gestión Info (Menor Índice)
- Muestra todas las tesis de gestión de información
- Ordenadas del índice más bajo al más alto
- Detalla para cada una:
  - Título y autor
  - Tipo (Informática / No Informática)
  - Nivel de aplicación
  - Total y promedio de horas
  - Índice de asesoría

## Ejemplos de Uso

### Ejemplo 1: Crear una Tesis de Gestión Informática

1. Haz clic en "Agregar Tesis"
2. Completa:
   - Tipo: "Gestión de Información"
   - Título: "Sistema de Inventario"
   - Autor: "Ana García"
   - ¿Es informática?: Marcado
   - Nivel: "Operativo"
3. Clic en "Crear Tesis"
4. En el diálogo de horas:
   - Enero: 10 horas
   - Febrero: 10 horas
   - Marzo: 12 horas
   - Abril: 11 horas
   - Mayo: 10 horas
   - Junio: 9 horas
5. Clic en "Guardar"

**Índice Calculado**: (10+10+12+11+10+9)/6 × 0.1 = 1.75
(Sin bonificación porque es informática)

### Ejemplo 2: Crear una Tesis de Investigación

1. Haz clic en "Agregar Tesis"
2. Completa:
   - Tipo: "Investigación"
   - Título: "Impacto del AI en Educación"
   - Autor: "Laura Pérez"
   - Métodos: "Estadístico, Experimental"
   - Campos: "Educación, Tecnología"
   - % Aplicabilidad: "75"
3. Clic en "Crear Tesis"
4. Registra 20 horas para cada mes
5. Guardar

**Índice Calculado**: (20 × 0.1) + (20 × 0.05) = 3.0

## Cálculo del Índice de Asesoría

### Fórmula Base
```
Promedio Mensual = (Horas Mes 1 + ... + Horas Mes 6) / 6
Índice Base = Promedio × 0.1
```

### Gestión de Información
```
Si es informática:
  Índice = Índice Base

Si NO es informática:
  Índice = Índice Base + (Promedio × 0.02)
```

### Investigación
```
Índice = Índice Base + (Promedio × 0.05)
```

## Datos de Prueba

El sistema carga automáticamente 3 tesis de prueba:

1. **Sistema de Inventario** (Gestión, Informática)
2. **Análisis de Procesos** (Gestión, No Informática)
3. **Impacto del AI en Educación** (Investigación)

Puedes verlas en los reportes inmediatamente.

## Solución de Problemas

### Error: "Maven no reconocido"
**Solución**: 
- En Windows: Asegúrate de que Maven está en `C:\maven\maven-3.9.11`
- O agrega manualmente: `$env:PATH = "C:\maven\maven-3.9.11\bin;$env:PATH"`

### Error: "No se abre la ventana JavaFX"
**Solución**:
- Verifica que Java 17 esté instalado: `java -version`
- En Windows, prueba ejecutar PowerShell como administrador

### Los botones no responden
**Solución**:
- Espera a que la compilación termine completamente
- Cierra y vuelve a abrir la aplicación

### Las horas no se guardan
**Solución**:
- Asegúrate de hacer clic en "Guardar" en el diálogo de horas
- Verifica que ingresaste valores numéricos válidos

## Atajos y Tips

- **Tab**: Navega entre campos en los diálogos
- **Enter**: Confirma un diálogo (equivalente a hacer clic en Aceptar)
- **Escape**: Cierra un diálogo sin guardar cambios
- Los campos de texto aceptan hasta 100 caracteres

## Contacto y Soporte

Para reportar bugs o sugerencias, contacta al equipo de desarrollo.

---
**Versión**: 1.0.0  
**Última actualización**: Noviembre 2025
