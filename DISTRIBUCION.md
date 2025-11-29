# 📦 DISTRIBUCION - TesisManager

Este documento explica cómo distribuir y compartir TesisManager con otros usuarios.

## Para Compartir con Otros (Lo Más Fácil)

### Opción A: Carpeta Comprimida (ZIP)

1. Abre el explorador de archivos
2. Ve a `dist/TesisManager` (dentro de la carpeta del proyecto)
3. Haz clic derecho en la carpeta `TesisManager`
4. Selecciona "Enviar a" → "Carpeta comprimida" (o "Comprimir")
5. Se creará un archivo `TesisManager.zip`
6. **Comparte este archivo** con otros usuarios

**Los usuarios receptores solo necesitan:**
- Descargar `TesisManager.zip`
- Extraer el archivo (clic derecho → Extraer todo)
- Ejecutar `TesisManager.exe` dentro de la carpeta extraída

### Opción B: Carpeta Comprimida con 7-Zip (Más Pequeño)

Si quieres un tamaño más pequeño:

1. Instala [7-Zip](https://www.7-zip.org/) (gratis)
2. Haz clic derecho en `dist/TesisManager`
3. Selecciona "7-Zip" → "Agregar al archivo..."
4. Guarda como `TesisManager.7z`

El archivo `.7z` es **~40% más pequeño** que `.zip`.

### Opción C: Carpeta Compartida en Red/Cloud

1. Copia la carpeta `dist/TesisManager` a:
   - **OneDrive**: para sincronización en la nube
   - **Google Drive**: carpeta compartida
   - **SharePoint**: si tu institución lo usa
   - **Servidor FTP/SFTP**: si dispones de uno

2. Comparte el enlace/ruta con otros usuarios

3. Los usuarios pueden:
   - Descargar la carpeta
   - Ejecutar `TesisManager.exe` directamente

## Especificaciones de Distribución

| Aspecto | Detalles |
|--------|---------|
| **Tamaño Total** | ~300-350 MB (incluida JRE) |
| **Tamaño Comprimido (ZIP)** | ~180-200 MB |
| **Tamaño Comprimido (7z)** | ~120-150 MB |
| **Requisitos** | Windows 10/11 (64 bits) |
| **Java Necesario** | ❌ NO — incluido en la carpeta |
| **Instalación** | 0 — solo descargar y ejecutar |

## Generación del Ejecutable (Para Desarrolladores)

Si necesitas regenerar o modificar la aplicación:

### Opción 1: Script Automatizado (Recomendado)

```powershell
# En PowerShell o CMD
cd "F:\ALE\LUEGO\DPOO PF"
.\build-executable.bat
```

El script:
- Compila el código con Maven
- Genera el uber-jar con todas las dependencias
- Crea el ejecutable portátil con `jpackage`
- Coloca el resultado en `dist/TesisManager`

### Opción 2: Comandos Manuales

```powershell
# 1. Compilar
mvn clean package -DskipTests

# 2. Generar ejecutable portátil
$javaHome = "C:\Program Files\BellSoft\LibericaJDK-17"
& "$javaHome\bin\jpackage.exe" `
  --type app-image `
  --input "target" `
  --name TesisManager `
  --main-jar "tesis-manager-1.0.0-all.jar" `
  --main-class "com.university.tesis.Main" `
  --app-version 1.0.0 `
  --description "Sistema de Gestión de Tesis" `
  --vendor "Universidad" `
  --dest "dist"
```

## Directorios de Salida

Después de ejecutar `build-executable.bat` o los comandos anteriores:

```
proyecto/
├── dist/
│   └── TesisManager/          ← ESTO es lo que compartes
│       ├── TesisManager.exe   ← Ejecutable (haz clic aquí)
│       ├── TesisManager.ico
│       ├── runtime/           ← JRE incluida
│       └── app/               ← Archivos de la aplicación
├── target/
│   ├── tesis-manager-1.0.0-all.jar    ← Uber-jar (para desarrollo)
│   └── tesis-manager-1.0.0.jar        ← JAR normal (para desarrollo)
└── ... (otros archivos del proyecto)
```

## Checklist de Distribución

Antes de compartir la carpeta `TesisManager`:

- [ ] La carpeta contiene `TesisManager.exe`
- [ ] La carpeta contiene la subcarpeta `runtime/`
- [ ] La carpeta contiene la subcarpeta `app/`
- [ ] Probaste que `TesisManager.exe` se ejecuta en tu máquina
- [ ] Comprimiste la carpeta (ZIP o 7z) si la compartes por correo o nube
- [ ] Incluiste instrucciones básicas (ver abajo)

## Email de Distribución Template

Cuando compartas con usuarios, puedes usar este template:

---

**Asunto**: TesisManager - Sistema de Gestión de Tesis v1.0.0

Hola,

Te adjunto **TesisManager**, una aplicación para gestionar tesis de facultad.

**Para usar:**
1. Descarga el archivo `TesisManager.zip` (adjunto)
2. Extrae el contenido (clic derecho → Extraer todo)
3. Abre la carpeta extraída
4. Haz doble clic en `TesisManager.exe`
5. ¡Listo!

**Características:**
- Registro de tesis (información y investigación)
- Cálculo automático de índices de asesoría
- Reportes: horas tutores e índices de gestión
- ❌ NO requiere instalar Java

**Sistema requerido:**
- Windows 10/11 (64 bits)
- Espacio en disco: ~300 MB

**Soporte:**
Para preguntas o reportar problemas, contacta a [tu correo/nombre].

Saludos,
[Tu nombre]

---

## Actualizaciones Futuras

Si necesitas actualizar la aplicación en el futuro:

1. Modifica el código en `src/`
2. Ejecuta `build-executable.bat` nuevamente
3. Se generará una nueva carpeta `TesisManager` en `dist/`
4. Distribuye la nueva versión

Los usuarios pueden simplemente reemplazar la carpeta anterior con la nueva.

## Soporte y Debugging

Si un usuario reporta problemas:

1. Pídele que ejecute `TesisManager.exe` desde CMD:
   ```cmd
   cd TesisManager
   TesisManager.exe
   ```

2. Captura cualquier mensaje de error que aparezca

3. Reporta el error (si aplica, contacta al desarrollador)

---

**Última actualización**: Noviembre 2025  
**Versión**: 1.0.0
