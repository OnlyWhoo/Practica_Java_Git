# GIT

## 1. ¿Qué es un repositorio en Git?

Un repositorio es una carpeta controlada por Git que guarda el historial de cambios del proyecto.
Se diferencia de un proyecto normal porque permite controlar versiones y recuperar cambios.

## 2. Áreas principales de Git

* Working Directory: donde editas archivos
* Staging Area: donde preparas cambios con `git add`
* Repository: donde se guardan los commits

## 3. Representación interna de cambios

Git usa objetos:

* blob: contenido de archivos
* tree: estructura de carpetas
* commit: versión del proyecto
* tag: marca una versión específica

## 4. Crear un commit

Se usa:

```bash
git commit -m "mensaje"
```

Guarda autor, fecha, mensaje y cambios realizados.

## 5. Diferencia entre pull y fetch

* `git fetch` descarga cambios sin mezclarlos
* `git pull` descarga y fusiona automáticamente

## 6. ¿Qué es una rama?

Es una línea independiente de desarrollo que permite trabajar sin afectar la versión principal.

## 7. Merge y conflictos

Para unir ramas:

```bash
git merge nombre_rama
```

Hay conflictos cuando dos ramas modifican la misma parte de un archivo.

## 8. Área de staging

El comando:

```bash
git add archivo
```

Envía cambios al staging.
Solo los archivos en staging se guardan en el commit.

## 9. Archivo .gitignore

Sirve para indicar archivos que Git no debe rastrear, por ejemplo:

* archivos temporales
* compilados
* carpetas innecesarias

## 10. commit --amend vs nuevo commit

* `git commit --amend` modifica el último commit
* un nuevo commit agrega otro registro al historial

## 11. git stash

Permite guardar cambios temporales sin hacer commit, útil para cambiar de rama rápidamente.

## 12. Deshacer cambios

* `git reset` mueve commits o quita archivos del staging
* `git revert` crea un commit que revierte cambios
* `git checkout` restaura archivos

## 13. origin y upstream

* origin: repositorio remoto principal
* upstream: repositorio original en un fork

## 14. Ver historial

* `git log` muestra commits
* `git diff` muestra diferencias
* `git show` muestra detalles de un commit
