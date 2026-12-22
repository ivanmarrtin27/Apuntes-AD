# Resumen de la programación de Acceso a Datos (curso 2026-2027)

IES Al-Ándalus, Departamento de Informática. CFGS Desarrollo de Aplicaciones Multiplataforma (DAM).

Fuente: [`Programacion_DAM_AD_26_27.pdf`](./Programacion_DAM_AD_26_27.pdf). Si algo de este resumen no cuadra con el PDF, manda el PDF. Las erratas detectadas están al final.

## Vista rápida

| | AD (0486) |
|---|---|
| Nombre | Acceso a Datos |
| Carga | 140 h (4 h/semana) |
| Unidades | 6 |
| RAs | 6 |

## Qué toca en el 2º trimestre: (unidades 4, 5 y 6)

| Unidad | RA | Peso del RA en el módulo | Horas | Trimestre | Contenidos |
|---|---|---|---|---|---|
| 4. **ORM / Hibernate** | RA3 | 25 % | 20 | 1º y 2º | Configuración, mapeo XML y por anotaciones, clases persistentes, estados de un objeto, transacciones, consultas (cláusulas, paginación, parámetros, funciones de grupo), herencia (`SINGLE_TABLE`, `JOINED`, `TABLE_PER_CLASS`), colecciones, asociaciones y joins |
| 5. BD **objeto-relacionales y orientadas a objetos** | RA4 | 5 % | 10 | 2º | SQL99, **PostgreSQL** (tipos estructurados y array, funciones, JDBC), BD de objetos, **OQL**, **Matisse**, OQL vía JDBC, transacciones |
| 6. Componentes de acceso a datos (**Spring Boot**) | RA6 | 10 % | 25 | 2º | APIs REST (crear y consumir), anotaciones de Spring, CRUD REST sobre BD relacional, relaciones bidireccionales, paquete `dto`, microservicios con MongoDB |

Spring Boot **sí** aparece, en la unidad 6. MongoDB (RA5, unidad 3) es del 1.er trimestre, pero se reutiliza en la unidad 6.

### Formación en empresa

Empieza la primera semana de marzo y cubre entre el 10 % y el 20 % de los RAs.

- AD: AF12, "Desarrollo de la capa de lógica de negocio de aplicaciones multiplataforma a medida para el entorno empresarial" (RA4).


La nota de esos RAs es la media aritmética entre la del centro y la de la empresa. La empresa valora: 10, 8, 6 y 5 si está superado; 4 y 2 si no.

---

## AD: resultados de aprendizaje y criterios

El peso del CE es sobre 100 dentro de su RA. "—" significa que el PDF no indica instrumento.

### RA1 (15 %), ficheros

"Desarrolla aplicaciones que gestionan información almacenada en ficheros identificando el campo de aplicación de los mismos y utilizando clases específicas."

| CE | Descripción | Peso | Instrumento |
|---|---|---|---|
| 1a | Se han utilizado clases para la gestión de ficheros y directorios. | 10 | — |
| 1b | Se han valorado las ventajas y los inconvenientes de las distintas formas de acceso. | 17 | Examen |
| 1c | Se han utilizado clases para recuperar información almacenada en ficheros. | 12 | Tarea |
| 1d | Se han utilizado clases para almacenar información en ficheros. | 17 | Tarea y examen |
| 1e | Se han utilizado clases para realizar conversiones entre diferentes formatos de ficheros. | 17 | Tarea |
| 1f | Se han previsto y gestionado las excepciones. | 10 | — |
| 1g | Se han probado y documentado las aplicaciones desarrolladas. | 17 | Tarea |

### RA2 (25 %), conectores (JDBC)

"Desarrolla aplicaciones que gestionan información almacenada en bases de datos relacionales identificando y utilizando mecanismos de conexión."

**Atención: el PDF usa dos letreados distintos desde el 2h.** Las correcciones del profesor usan el de la tabla de la unidad (por ejemplo, 2.h = liberación de objetos), así que esta tabla se ordena por ese.

| CE (unidad y correcciones) | CE en tablas de ponderación | Descripción | Peso | Instrumento |
|---|---|---|---|---|
| 2a | 2a | Se han valorado las ventajas e inconvenientes de utilizar conectores. | 11 | Examen |
| 2b | 2b | Se han utilizado gestores de bases de datos embebidos e independientes. | 8 | Tarea |
| 2c | 2c | Se ha utilizado el conector idóneo en la aplicación. | 11 | Examen |
| 2d | 2d | Se ha establecido la conexión. | 11 | Examen |
| 2e | 2e | Se ha definido la estructura de la base de datos. | 8 | Tarea |
| 2f | 2f | Se han desarrollado aplicaciones que modifican el contenido de la base de datos. | 7 | Tarea |
| 2g | 2g | Se han definido los objetos destinados a almacenar el resultado de las consultas. | 8 | Tarea |
| **2h** | 2i | Se han eliminado los objetos una vez finalizada su función. | 11 | Tarea |
| **2i** | 2j | Se han gestionado las transacciones. | 9 | Examen |
| **2j** | 2k | Se han ejecutado procedimientos almacenados en la base de datos. | 9 | Tarea |
| **2k** | 2h | Se han desarrollado aplicaciones que efectúan consultas y modificaciones. (En la tabla de ponderación: "que efectúan consultas".) | 7 | Tarea |

### RA3 (25 %), ORM, 1.er y 2º trimestre

"Gestiona la persistencia de los datos identificando herramientas de mapeo objeto relacional (ORM) y desarrollando aplicaciones que las utilizan."

| CE | Descripción | Peso | Instrumento |
|---|---|---|---|
| 3a | Se ha instalado la herramienta ORM. | 5 | — |
| 3b | Se ha configurado la herramienta ORM. | 5 | — |
| 3c | Se han definido configuraciones de mapeo. | 15 | — |
| 3d | Se han aplicado mecanismos de persistencia a los objetos. | 15 | — |
| 3e | Se han desarrollado aplicaciones que realizan consultas usando el lenguaje SQL. | 25 | — |
| 3f | Se han gestionado las transacciones. | 10 | — |
| 3g | Se han desarrollado aplicaciones que modifican y recuperan objetos persistentes. | 25 | — |

### RA4 (5 %), objeto-relacionales y orientadas a objetos, 2º trimestre

"Desarrolla aplicaciones que gestionan la información almacenada en bases de datos objeto relacionales y orientadas a objetos valorando sus características y utilizando los mecanismos de acceso incorporados."

| CE | Descripción | Peso | Instrumento |
|---|---|---|---|
| 4a | Se han identificado las ventajas e inconvenientes de las bases de datos que almacenan objetos. | 12,5 | Examen |
| 4b | Se han establecido y cerrado conexiones. | 12,5 | Examen |
| 4c | Se ha gestionado la persistencia de objetos simples. | 12,5 | Examen |
| 4d | Se ha gestionado la persistencia de objetos estructurados. | 12,5 | Examen |
| 4e | Se han desarrollado aplicaciones que realizan consultas. | 12,5 | Examen |
| 4f | Se han modificado los objetos almacenados. | 12,5 | Examen |
| 4g | Se han gestionado las transacciones. | 12,5 | Examen |
| 4h | Se han probado y documentado las aplicaciones desarrolladas. | 12,5 | Examen |

### RA5 (20 %), documentales (MongoDB), 1.er trimestre

"Desarrolla aplicaciones que gestionan la información almacenada en bases de datos documentales nativas evaluando y utilizando clases específicas."

| CE | Descripción | Peso | Instrumento |
|---|---|---|---|
| 5a | Se han valorado las ventajas e inconvenientes de utilizar bases de datos documentales nativas. | 15 | — |
| 5b | Se ha establecido la conexión con la base de datos. | 15 | — |
| 5c | Se han desarrollado aplicaciones que efectúan consultas sobre el contenido de la base de datos. | 25 | — |
| 5d | Se han añadido y eliminado colecciones de la base de datos. | 10 | — |
| 5e | Se han desarrollado aplicaciones para añadir, modificar y eliminar documentos de la base de datos. | 35 | — |

### RA6 (10 %), componentes (Spring Boot), 2º trimestre

"Programa componentes de acceso a datos identificando las características que debe poseer un componente y utilizando herramientas de desarrollo."

| CE | Descripción | Peso | Instrumento |
|---|---|---|---|
| 6a | Se han valorado las ventajas e inconvenientes de utilizar programación orientada a componentes. | 5 | — |
| 6b | Se han identificado herramientas de desarrollo de componentes. | 5 | — |
| 6c | Se han programado componentes que gestionan información almacenada en ficheros. | 5 | — |
| 6d | Se han programado componentes que gestionan mediante conectores información almacenada en bases de datos. | 20 | — |
| 6e | Se han programado componentes que gestionan información usando mapeo objeto relacional. | 20 | — |
| 6f | Se han programado componentes que gestionan información almacenada en bases de datos objeto relacionales y orientadas a objetos. | 5 | — |
| 6g | Se han programado componentes que gestionan información almacenada en una base de datos documental nativa. | 5 | — |
| 6h | Se han probado y documentado los componentes desarrollados. | 10 | — |
| 6i | Se han integrado los componentes desarrollados en aplicaciones. | 25 | — |

---

## Evaluación

### Instrumentos

- **Tareas online:** por unidad, en clase o en casa. Se corrigen después en la pizarra.
- **Tareas presenciales:** empiezan y terminan en clase, no se pueden entregar después. El enunciado indica los CE que se evalúan.
- **Exámenes:** tipo test en Moodle, cada pregunta asociada a un CE.
- Las tareas prácticas se corrigen con **rúbrica**.

### Calificación

- Nota de cada evaluación: media **ponderada** según la programación de los CE tratados en ella.
- Nota final del módulo: media ponderada de **todos** los CE.
- Se supera con una nota **igual o superior a 5**.

### Copias (texto literal)

> La copia fehaciente detectada en cualquier actividad conllevará la calificación de un 0 en cada uno de los criterios de evaluación evaluados, tanto a la persona que copia como a la persona que se deja copiar. En cualquier caso, si por parte del profesorado hay algún tipo de duda en la realización de una actividad, se llamará a las partes implicadas a que realicen una defensa de la misma. En tal situación, si alguna de las partes no es capaz de superar dicha defensa, se actuará como en el caso anteriormente citado.

### Asistencia y recuperación

- La evaluación continua exige asistir al menos al **80 %** de las horas, incluida la formación en empresa.
- Si se pierde: actividades de recuperación entre el 10 y el 22 de junio.
- Primera convocatoria final: no antes del 22 de mayo. Segunda: no antes del 15 de junio (también sirve para subir nota).

---

## Erratas y dudas detectadas en el PDF

1. **AD, RA2:** dos letreados distintos (ver la tabla de RA2).
2. **Horas:** las tablas de temporalización suman 66 h en PSP (de 105) y 95 h en AD (de 140). Los PDF no detallan a qué corresponde el resto.
3. **Empresa, valor máximo:** la columna sale cortada en el PDF ("1"); se interpreta como 10.
