@echo off
REM Script para compilar y generar el ejecutable portátil de TesisManager
REM Requiere: Java 17+, Maven, y jpackage disponible

setlocal enabledelayedexpansion

echo ====================================================
echo   TesisManager - Generador de Ejecutable Portable
echo ====================================================
echo.

REM Detectar rutas
set JAVA_HOME=C:\Program Files\BellSoft\LibericaJDK-17
set MAVEN_HOME=C:\maven\maven-3.9.11

REM Validar Java
if not exist "%JAVA_HOME%\bin\java.exe" (
    echo [ERROR] Java no encontrado en %JAVA_HOME%
    echo Instala Java 17 o actualiza JAVA_HOME en este script
    pause
    exit /b 1
)

REM Validar Maven
if not exist "%MAVEN_HOME%\bin\mvn.cmd" (
    echo [ERROR] Maven no encontrado en %MAVEN_HOME%
    echo Instala Maven 3.8+ o actualiza MAVEN_HOME en este script
    pause
    exit /b 1
)

REM Validar jpackage
if not exist "%JAVA_HOME%\bin\jpackage.exe" (
    echo [ERROR] jpackage no encontrado en %JAVA_HOME%\bin
    echo Asegúrate de usar Java 14+
    pause
    exit /b 1
)

echo [OK] Java, Maven y jpackage detectados
echo.

REM Paso 1: Compilar
echo [PASO 1/3] Compilando el proyecto con Maven...
call "%MAVEN_HOME%\bin\mvn.cmd" clean package -DskipTests
if %ERRORLEVEL% neq 0 (
    echo [ERROR] La compilación falló
    pause
    exit /b 1
)
echo [OK] Compilación exitosa
echo.

REM Paso 2: Generar app-image
echo [PASO 2/3] Generando aplicación portátil con jpackage...
set PROJECT_DIR=%CD%
set DIST_DIR=%PROJECT_DIR%\dist

if exist "%DIST_DIR%" rmdir /s /q "%DIST_DIR%"
mkdir "%DIST_DIR%"

call "%JAVA_HOME%\bin\jpackage.exe" ^
  --type app-image ^
  --input "%PROJECT_DIR%\target" ^
  --name TesisManager ^
  --main-jar "tesis-manager-1.0.0-all.jar" ^
  --main-class "com.university.tesis.Main" ^
  --app-version 1.0.0 ^
  --description "Sistema de Gestión de Tesis para Facultades Universitarias" ^
  --vendor "Universidad" ^
  --dest "%DIST_DIR%"

if %ERRORLEVEL% neq 0 (
    echo [ERROR] jpackage falló
    pause
    exit /b 1
)
echo [OK] Aplicación portátil generada
echo.

REM Paso 3: Confirmación
echo [PASO 3/3] Verificando resultado...
if exist "%DIST_DIR%\TesisManager\TesisManager.exe" (
    echo [OK] Ejecutable generado correctamente
    echo.
    echo ====================================================
    echo   ¡LISTO! Tu aplicación está lista para ejecutar
    echo ====================================================
    echo.
    echo Ubicación: %DIST_DIR%\TesisManager\
    echo Ejecutable: TesisManager.exe
    echo.
    echo Próximos pasos:
    echo 1. Abre la carpeta: %DIST_DIR%\TesisManager\
    echo 2. Haz doble clic en TesisManager.exe
    echo 3. ¡Disfruta de TesisManager!
    echo.
    echo Puedes:
    echo - Copiar la carpeta TesisManager a cualquier ubicación
    echo - Crear un acceso directo en el escritorio
    echo - Compartir la carpeta con otros usuarios (funciona sin Java instalado)
    echo.
) else (
    echo [ERROR] No se generó el ejecutable
    pause
    exit /b 1
)

echo Presiona una tecla para salir...
pause
