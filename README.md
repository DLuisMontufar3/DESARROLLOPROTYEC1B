# TutorAlerta — Sprint 2

## 1. Información del proyecto

- **Equipo:** Equipo 4.
- **Escenario B:** Sistema de alerta temprana de riesgo académico.
- **Institución:** Escuela Politécnica Nacional.
- **Sprint:** 2.

## 2. Descripción

TutorAlerta es una aplicación de escritorio desarrollada en Java que permite al tutor gestionar los estudiantes, registrar la asistencia y almacenar las calificaciones de un curso.

El Sprint 1 establece la base del sistema de seguimiento académico mediante la implementación de tres historias de usuario y la persistencia de información en archivos CSV.

## 3. Integrantes y roles — Sprint 1

| Integrante | Nombre | Rol | Responsabilidad |
|---|---|---|---|
| 1 | Luis Montufar | Product Owner y desarrollador | HU-B1: Registro de estudiantes |
| 2 | Damian Ushiña | Scrum Master y desarrollador | HU-B2: Registro de asistencia |
| 3 | Vianca Guzman | Desarrolladora | HU-B3: Registro de notas |
| 4 | Anthony Cuenca | Desarrollador | Integración, pruebas, ejecutable JAR y documentación |

### Distribución vigente de responsabilidades — Sprint 2

| Integrante | Nombre | Responsabilidades |
|---|---|---|
| 1 | Vianca Guzman | Scrum Master, desarrollo y documentación |
| 2 | Anthony Cuenca | Desarrollo, integración, JAR y persistencia |
| 3 | Damian Ushiña | Desarrollo, validaciones, pruebas cruzadas y DoD |
| 4 | Luis Montufar | Desarrollo, interfaz gráfica y pruebas cruzadas |

## 4. Historias de usuario implementadas

### HU-B1 — Registro de estudiantes

- Registro de estudiantes mediante cédula, nombres, apellidos y correo electrónico.
- Validación de cédula única de 10 dígitos.
- Validación del correo electrónico: debe tener el formato `nombre@gmail.com`; en caso contrario se informa que el correo no es válido.
- Visualización de estudiantes ordenados por apellido.
- Edición de datos personales sin modificar la cédula.
- Persistencia de registros.

### HU-B2 — Registro de asistencia

- Selección de la fecha de la sesión.
- Carga de estudiantes registrados.
- Marcación de estudiantes presentes y ausentes.
- Registro de asistencia de todo el curso.
- Prevención de sesiones duplicadas por fecha.
- Recuperación de sesiones almacenadas.

### HU-B3 — Registro de notas

- Registro del nombre y fecha de una evaluación.
- Carga de estudiantes del curso.
- Ingreso de calificaciones individuales.
- Validación de valores numéricos y hasta dos decimales.
- Almacenamiento y recuperación de evaluaciones y calificaciones.

La escala implementada es de 0 a 20, conforme a la regla general del escenario B. Su confirmación definitiva está pendiente debido a una discrepancia en el criterio de aceptación de HU-B3.

### HU-B4 — Ficha del estudiante

- Consulta de la ficha académica individual.
- Visualización del porcentaje de asistencia.
- Cálculo del promedio de calificaciones.
- Visualización de notas y fechas de inasistencia.
- Identificación de estudiantes sin sesiones o sin notas.

### HU-B5 — Clasificación de riesgo académico

- Evaluación del estudiante a partir de sus registros.
- Clasificación del riesgo en Alto, Medio y Bajo.
- Prioridad del riesgo Alto sobre el Medio.
- Tratamiento de registros sin asistencia o sin notas.
- Lista de estudiantes en riesgo Alto y Medio.
- Ordenamiento por nivel de riesgo y apellido.

## 5. Tecnologías utilizadas

- Java 21.
- Java Swing.
- Apache NetBeans.
- Apache Ant.
- Apache Maven y JUnit 5 para pruebas automatizadas.
- Archivos CSV.
- Git y GitHub.
- Trello para la gestión del Sprint mediante Scrum.

## 6. Estructura del proyecto

```text
DESARROLLOPROTYEC1B/
├── datos/
│   ├── estudiantes.csv
│   ├── asistencia.csv
│   ├── evaluaciones.csv
│   └── notas.csv
├── dist/
│   └── TutorAlerta.jar
├── nbproject/
├── src/
│   └── tutoralerta/
│       ├── app/
│       ├── modelo/
│       ├── persistencia/
│       ├── servicio/
│       └── vista/
├── build.xml
├── manifest.mf
├── .gitignore
└── README.md
```

### Organización de paquetes

- **app:** punto de entrada de la aplicación.
- **modelo:** entidades del sistema.
- **persistencia:** almacenamiento y recuperación de información mediante CSV.
- **servicio:** reglas de negocio y validaciones.
- **vista:** interfaces gráficas desarrolladas con Swing:
  - `MenuPrincipal`: ventana única del sistema; contiene el menú y muestra cada módulo dentro de la misma ventana.
  - `PanelEstudiantes`, `PanelAsistencia` y `PanelNotas`: los módulos del Sprint 1, ampliados con la ficha del estudiante y la lista de riesgo en el Sprint 2.
  - `Estilo`: paleta de colores, fuentes y componentes visuales comunes.
  - `Mensajes`: ventanas emergentes con título, icono y color según el tipo de mensaje.

## 7. Requisitos de ejecución

- Java 21 o una versión posterior compatible.
- Entorno gráfico de escritorio.

No es necesario instalar NetBeans para ejecutar el archivo JAR.

## 8. Instrucciones de ejecución

### Clonar el repositorio

```bash
git clone https://github.com/DLuisMontufar3/DESARROLLOPROTYEC1B.git
cd DESARROLLOPROTYEC1B
```

### Verificar la versión de Java

```bash
java -version
```

### Ejecutar la aplicación

Desde la carpeta raíz del proyecto:

```bash
java -jar dist/TutorAlerta.jar
```

El sistema es una sola ventana: el menú principal permite acceder a los módulos de estudiantes, asistencia, notas, ficha académica y lista de riesgo, y cada módulo tiene el botón **Menú principal** para volver sin cerrar la aplicación.

Los mensajes emergentes usan colores y títulos descriptivos: verde para **Cambio exitoso**, rojo para **Error** y amarillo para **Alerta**.

La aplicación debe ejecutarse desde la carpeta raíz para acceder correctamente al directorio relativo `datos/`.

## 9. Archivos de persistencia

| Archivo | Información almacenada |
|---|---|
| estudiantes.csv | Cédula, nombres, apellidos y correo electrónico |
| asistencia.csv | Cédula, fecha y estado de asistencia |
| evaluaciones.csv | Identificador, nombre y fecha de evaluación |
| notas.csv | Identificador de evaluación, cédula y calificación |

La aplicación conserva los registros después de cerrar y volver a iniciar el programa.

## 10. Datos de prueba originales del Sprint 1

El proyecto incluye un conjunto de datos para comprobar el funcionamiento de los tres módulos:

- 8 estudiantes registrados (con correo `@gmail.com`).
- 1 sesión de asistencia.
- 6 estudiantes presentes y 2 ausentes.
- 1 evaluación registrada.
- 8 calificaciones almacenadas.

## 11. Pruebas realizadas

Durante la integración se realizaron verificaciones de:

- Navegación entre los tres módulos y regreso al menú principal desde cada uno.
- Registro y edición de estudiantes.
- Validación de cédulas y de correos `@gmail.com`.
- Registro de asistencia.
- Prevención de sesiones duplicadas.
- Validación de calificaciones.
- Persistencia e integridad de los archivos CSV.
- Ejecución del archivo JAR fuera del entorno de desarrollo.

### Pruebas automatizadas — Sprint 2

Las pruebas unitarias se implementaron con JUnit 5.

Desde NetBeans, abrir el proyecto pruebas-maven y
seleccionar Test en el menú contextual del proyecto.

Desde la terminal, ejecutar en la raíz:

```bash
mvn -f pruebas-maven/pom.xml clean test
```

Las pruebas cubren la ficha académica, la clasificación
de riesgo, la lista de riesgo y la evaluación del estudiante.

Resultado del 23/12/2026: 21 pruebas ejecutadas, 0 fallos, 0 errores y 0 omitidas.

### Convención de commits

- test: incorporación de pruebas automatizadas.
- feat: implementación de funcionalidades.
- refactor: mejoras internas sin cambiar el comportamiento.
- fix: corrección de defectos.
- docs: actualización de documentación.
- build: actualización del ejecutable.

## 12. Gestión del proyecto

El equipo utiliza Scrum para organizar el desarrollo mediante sprints.

El tablero de Trello contiene las tareas, responsables, etiquetas por historia de usuario, criterios de finalización y seguimiento de las revisiones.

**Tablero de Trello del Sprint 1:** https://trello.com/b/XTIZYc2v/tutoralerta-sprint-1

**Tablero de Trello del Sprint 2:** https://trello.com/b/6b17826ad4f0b3b4838630f8

**Repositorio GitHub:** https://github.com/DLuisMontufar3/DESARROLLOPROTYEC1B

---

Equipo 4 — Escuela Politécnica Nacional.
