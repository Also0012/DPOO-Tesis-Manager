@echo off
setlocal enabledelayexpansion

echo.
echo ==================================================
echo   Sistema de Gestión de Tesis - Iniciador
echo ==================================================
echo.

REM Verificar si Maven está disponible
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    if defined MAVEN_HOME (
        echo [INFO] Usando MAVEN_HOME: %MAVEN_HOME%
        set "PATH=%MAVEN_HOME%\bin;!PATH!"
    ) else (
        echo [INFO] Maven no se encontró en el PATH
        echo [INFO] Agregando Maven desde AppData...
        set "PATH=%LOCALAPPDATA%\Programs\apache-maven-3.9.5\bin;!PATH!"
    )
)

REM Verificar nuevamente
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo [ERROR] Maven no disponible. Por favor instala Maven primero.
    echo [ERROR] Visita: https://maven.apache.org/download.cgi
    pause
    exit /b 1
)

echo [OK] Maven disponible
echo.

REM Ejecutar la aplicación
echo [INFO] Compilando y ejecutando la aplicación...
mvn javafx:run

if %errorlevel% neq 0 (
    echo [ERROR] Error durante la ejecución
    pause
    exit /b 1
)

echo.
echo [OK] Aplicación finalizada
pause
