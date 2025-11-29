# Subir Proyecto a GitHub

## Requisitos previos
- Git instalado en tu máquina (descarga desde https://git-scm.com/download/win si aún no lo tienes)
- Cuenta de GitHub (https://github.com)
- Token o SSH key configurado en GitHub

## Pasos para subir el proyecto

### 1. Abrir PowerShell en la carpeta del proyecto
```powershell
cd "C:\Users\dix27\Desktop\DPOO PF\DPOO PF"
```

### 2. Inicializar repositorio Git (si aún no existe)
```powershell
git init
git config user.name "Tu Nombre"
git config user.email "tu.email@example.com"
```

### 3. Agregar todos los archivos
```powershell
git add .
```

### 4. Hacer el primer commit
```powershell
git commit -m "Initial commit: Tesis Manager - Sistema de Gestión de Tesis"
```

### 5. Crear repositorio en GitHub
1. Ve a https://github.com/new
2. Crea un repositorio nuevo llamado "DPOO-Tesis-Manager" (o el nombre que prefieras)
3. **NO inicialices con README, .gitignore o licencia** (ya tienes archivos locales)

### 6. Conectar repositorio remoto
Reemplaza `TU_USUARIO` con tu usuario de GitHub y `NOMBRE_REPO` con el nombre del repositorio:

**Opción A: HTTPS (más fácil)**
```powershell
git remote add origin https://github.com/TU_USUARIO/NOMBRE_REPO.git
git branch -M main
git push -u origin main
```

**Opción B: SSH (más seguro, requiere configuración previa)**
```powershell
git remote add origin git@github.com:TU_USUARIO/NOMBRE_REPO.git
git branch -M main
git push -u origin main
```

### 7. Verificar que subió correctamente
```powershell
git remote -v
git branch -a
```

## Archivos que se incluirán

- ✓ Código fuente Java (`src/`)
- ✓ Documentación (README.md, ARQUITECTURA.md, etc.)
- ✓ Configuración Maven (`pom.xml`)
- ✓ Diagrama UML (`docs/tesis_manager.puml` y `tesis_manager.png`)
- ✓ Scripts de ejecución (`run.bat`, `run.sh`)

## Archivos que se IGNORARÁN (si creas `.gitignore`)

Se recomienda crear un archivo `.gitignore` en la raíz del proyecto con:

```
# Maven
target/
*.jar
*.pom
pom.xml.tag
pom.xml.releaseBackup

# IDE
.vscode/
.idea/
*.swp
*.swo
*~

# OS
.DS_Store
Thumbs.db

# Build
*.class
*.jar
*.exe
```

## Troubleshooting

### "authentication failed"
- Usar HTTPS: instala Git Credential Manager o genera un Personal Access Token en GitHub
- Usar SSH: configura tus claves SSH en GitHub

### "Please tell me who you are"
```powershell
git config --global user.name "Tu Nombre"
git config --global user.email "tu.email@example.com"
```

### Ver cambios antes de hacer push
```powershell
git status
git diff
```

### Ver historial de commits
```powershell
git log --oneline
```

## Después de subir: Actualizaciones futuras

Para subir nuevos cambios:
```powershell
git add .
git commit -m "Descripción de cambios"
git push origin main
```

---

¿Necesitas ayuda configurando las claves SSH o generando un token de acceso?
