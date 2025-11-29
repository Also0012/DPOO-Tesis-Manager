#!/bin/bash

echo ""
echo "=================================================="
echo "  Sistema de Gestión de Tesis - Iniciador"
echo "=================================================="
echo ""

# Verificar si Maven está disponible
if ! command -v mvn &> /dev/null; then
    echo "[ERROR] Maven no se encontró. Por favor instala Maven primero."
    exit 1
fi

echo "[OK] Maven disponible"
echo ""

# Ejecutar la aplicación
echo "[INFO] Compilando y ejecutando la aplicación..."
mvn javafx:run

if [ $? -ne 0 ]; then
    echo "[ERROR] Error durante la ejecución"
    exit 1
fi

echo ""
echo "[OK] Aplicación finalizada"
