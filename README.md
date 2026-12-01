# ☕ Programación 2 — TUDAI (2024)

[![CI](https://github.com/SantiagoMacht/programacion-2-tudai/actions/workflows/ci.yml/badge.svg)](https://github.com/SantiagoMacht/programacion-2-tudai/actions/workflows/ci.yml)

Mis trabajos prácticos de **Programación 2** (programación orientada a objetos en **Java**) de la Tecnicatura Universitaria en Desarrollo de Aplicaciones Informáticas, UNICEN, 2024.

El recorrido va de clases y objetos a **patrones de diseño**: herencia, polimorfismo, clases abstractas, búsquedas con filtros combinables, el patrón **Composite** y ordenamientos con `Comparator`. Son 13 proyectos y 199 archivos; todos compilan y se verifican automáticamente en cada cambio.

---

## 📚 Trabajos prácticos

| TP | Tema | Qué se modela | Conceptos |
|---|---|---|---|
| [TP1](tp01-clases-y-objetos) | Clases y objetos | Persona, electrodoméstico, punto geométrico, rectángulo | Encapsulamiento, constructores, `toString`, fechas con `LocalDate` |
| [TP2](tp02-relaciones-entre-clases) | Relaciones entre clases | Agenda de reuniones, gasto público (país, provincia, ciudad), turnos de un club deportivo, series con temporadas y episodios | Asociación y composición, colecciones (`ArrayList`) |
| [TP4](tp04-herencia) | Herencia | Alarmas (simple y con sensor), sueldos por tipo de empleado, contingente de una selección de fútbol, productos avícolas | `extends`, `super`, sobrescritura de métodos |
| [TP5](tp05-herencia-y-polimorfismo) | Herencia y polimorfismo | Jardín de plantas, convertidor de medidas, pila de elementos, sombrero seleccionador | Polimorfismo, ligadura dinámica |
| [TP6](tp06-clases-abstractas) | Clases abstractas | Videoclub (alquiler de películas y vehículos), centro de cómputo con cola de procesos | Clases y métodos abstractos |
| [TP7](tp07-busquedas-con-filtros) | Búsquedas | Agroquímicos, archivo de un historiador, vivero, tablero de fichas, plataforma de películas | Filtros como objetos que se combinan con `And`, `Or` y `Not` |
| [TP8](tp08-composite) | Patrón Composite | Envíos postales y combos, tareas compuestas y repetitivas, exámenes por unidades | Composite: un elemento y un grupo se tratan igual |
| [TP9](tp09-busquedas-compuestas) | Búsquedas compuestas | Cartas a Papá Noel en buzones, sitio web de noticias por secciones | Composite + búsquedas recursivas con condiciones |
| [TP11](tp11-composite-busquedas-y-comparadores) | Integrador | Club de fútbol 5 (socios y alquileres), noticias, tareas y recursos de un proyecto, figuritas coleccionables, robot programable | Composite, condiciones combinables y `Comparator` compuestos |

## 🚀 Cómo ejecutarlo

Requiere **Java 21 o superior**.

**Con un IDE (IntelliJ IDEA o Eclipse):** abrí la carpeta de un TP como proyecto y marcá su carpeta `src` como raíz de código fuente. En TP2, cada ejercicio es un proyecto aparte con su propio `src`.

**Desde la terminal** (Git Bash, Linux o Mac), por ejemplo el ejercicio 3 del TP4 (sueldos):

```bash
cd tp04-herencia
javac -d out $(find src -name "*.java")
java -cp out ejercicio3.ejecutable
```

En PowerShell, la compilación es:
```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```

## ✅ Verificación automática

Cada push compila los 13 proyectos con GitHub Actions ([`.github/workflows/ci.yml`](.github/workflows/ci.yml)). Si algo deja de compilar, la insignia de arriba se pone en rojo.

## 📝 Qué no está y por qué

- **Ejemplos de clase:** algunos ejercicios usaban el código de ejemplo de la cátedra tal cual (TP5 ej. 5, TP8 ej. 1 y TP11 ej. 2, los tres de sistemas de archivos o cooperativas). No son míos, así que no están.
- **Ejercicios sin terminar:** TP8 ej. 3, TP9 ej. 3 y TP11 ej. 6 quedaron incompletos y no compilan. Los voy a terminar y agregar.
- **Enunciados y exámenes:** los enunciados son material de la cátedra y no se incluyen, y tampoco resoluciones de parciales. Los TP3 y TP10 no están en este repositorio.

## 👤 Autor

**Santiago Macht** — estudiante de la Tecnicatura Universitaria en Desarrollo de Aplicaciones Informáticas (UNICEN, Tandil).

El código es mío, escrito durante la cursada. La organización de este repositorio, la verificación automática y este README se prepararon con asistencia de IA (Claude Code, de Anthropic).
