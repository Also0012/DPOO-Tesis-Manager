# 📦 Instalación de TesisManager

## Resumen Ejecutivo

**TesisManager** ahora está disponible como una **aplicación portátil para Windows** que **no requiere tener Java instalado en tu computadora**. La aplicación incluye todo lo necesario (JRE integrada) para ejecutarse inmediatamente.

---

## Opción 1: Usar la Carpeta Portátil (Recomendado para Pruebas)

### Requisitos
- **Windows 10/11** (64 bits)
- Espacio en disco: ~300 MB
- Sin necesidad de instalar nada

### Pasos

1. **Descarga** la carpeta `TesisManager` del proyecto (ubicada en `dist/TesisManager`).

2. **Copia** la carpeta `TesisManager` a la ubicación donde desees (ej. Escritorio, Documentos, Descargas, etc.).

3. **Ejecuta** el archivo `TesisManager.exe` dentro de la carpeta:
   - Haz doble clic en `TesisManager.exe`
   - O arrastra y suelta la carpeta a cualquier ubicación y ejecuta el .exe

4. **Listo** — la aplicación se abrirá sin necesidad de Java instalado.

### Contenido de la Carpeta
```
TesisManager/
├── TesisManager.exe        (Ejecutable principal - HAZ CLIC AQUÍ)
├── TesisManager.ico        (Icono de la aplicación)
├── runtime/                (JRE incluida - NO TOCAR)
└── app/                    (Archivos de la aplicación - NO TOCAR)
```

### Ventajas
✅ Portátil — copia y pega en cualquier lado  
✅ Independiente — no necesita Java instalado  
✅ Sin instalador — sin registro en el sistema  
✅ Fácil de eliminar — solo borra la carpeta  

---

## Opción 2: Crear un Acceso Directo en el Escritorio

Para acceder rápidamente sin abrir carpetas:

1. **Haz clic derecho** en `TesisManager.exe` (dentro de la carpeta `TesisManager`).

2. **Selecciona** "Enviar a" → "Escritorio (crear acceso directo)".

3. **Listo** — ahora tienes un acceso directo en el escritorio. Haz clic en él para iniciar la aplicación.

---

## Opción 3: Crear un Lanzador desde cmd (Avanzado)

Si prefieres una forma automatizada:

1. **Abre** Bloc de Notas.

2. **Copia** y **pega** lo siguiente:
   ```batch
   @echo off
   start "" "%CD%\TesisManager\TesisManager.exe"
   pause
   ```

3. **Guarda** el archivo como `Iniciar.bat` en la carpeta padre de `TesisManager`.

4. **Ejecuta** `Iniciar.bat` para lanzar la aplicación.

---

## Primeros Pasos en la Aplicación

1. **Pantalla Principal**: verás un menú con opciones para:
   - **Agregar Tesis**: registra una nueva tesis (informática o de investigación)
   - **Reporte Total Horas Tutores**: muestra las horas totales registradas con tutores para tesis de investigación
   - **Reporte Gestión con Menor Índice**: lista las tesis de gestión de información ordenadas por índice de asesoría (menores primero)

2. **Agregar una Tesis**:
   - Haz clic en "Agregar Tesis"
   - Selecciona el tipo (Gestión de Información o Investigación)
   - Completa los datos requeridos
   - Registra las horas mensuales (6 meses de semestre)

3. **Ver Reportes**:
   - Los botones de reporte calculan y muestran los resultados automáticamente

---

## Requisitos del Sistema

| Componente | Requisito |
|-----------|-----------|
| **SO** | Windows 10/11 (64 bits) |
| **Memoria RAM** | Mínimo 512 MB; recomendado 2 GB |
| **Espacio en Disco** | ~300 MB (incluida JRE) |
| **Java** | ❌ NO requerido (incluido en la aplicación) |
| **Otros** | Ninguno |

---

## Solución de Problemas

### "No se puede abrir TesisManager.exe"
- Verifica que la carpeta `TesisManager` esté completa (contiene `runtime/` y `app/`)
- Intenta mover la carpeta a una ruta sin caracteres especiales (ej. `C:\Apps\TesisManager` en lugar de `C:\Mi Aplicación\TesisManager`)

### "La aplicación se abre pero cierra inmediatamente"
- Abre una terminal (cmd) en la carpeta `TesisManager`
- Ejecuta: `TesisManager.exe` y observa los mensajes de error
- Si ves errores sobre JavaFX, verifica que la subcarpeta `runtime` existe

### "Acceso denegado" al ejecutar
- Haz clic derecho en `TesisManager.exe` → Propiedades
- Comprueba que no hay un atributo de "Solo lectura" activado
- Si lo hay, desmárcalo y acepta

### Otro problema
- Consulta la sección de **Contacto** en `README.md`

---

## Desinstalación

Para desinstalar **TesisManager**:
1. Simplemente **elimina la carpeta** `TesisManager`
2. Si creaste un acceso directo, **elimina también el acceso directo** del escritorio

¡Listo! No quedan archivos del sistema ni entradas de registro.

---

## Próximos Pasos

- Consulta `GUIA_USO.md` para aprender cómo usar todas las características
- Revisa `README.md` para información general del proyecto

---

## Información Técnica (Opcional)

- **Desarrollado con**: Java 17, JavaFX 21, Maven
- **Tamaño JRE incluida**: ~200 MB (comprimida durante empaquetado)
- **Portabilidad**: La carpeta es completamente portátil; puedes copiarla a USB y ejecutarla en otra máquina
- **Datos**: Los datos se guardan en memoria (sesión); no se persisten entre ejecuciones (comportamiento actual de demostración)

---

**Última actualización**: Noviembre 2025  
**Versión**: 1.0.0
