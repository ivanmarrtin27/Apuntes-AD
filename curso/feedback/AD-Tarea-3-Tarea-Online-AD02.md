# Corrección: AD Tarea 3: Tarea Online AD02 (taller mecánico con MySQL)

| Campo | Valor |
|---|---|
| Módulo | Acceso a Datos (AD) |
| Tarea | Tarea 3: Tarea Online AD02, taller mecánico con persistencia en MySQL |
| Profesor | Andrés Rubio del Río |
| Fecha de recepción | 2026-12-22 |
| Nota final | **9,00 / 10** |

Identificación comprobada contra el proyecto local `Martin_Molina_Ivan_AD_Tarea02`: coinciden `ModeloCascada.java` (líneas 103–119), `MySQL.java` (líneas 19–30) y Connector/J 8.4.0.

## Calificaciones por CE

| CE | Aspecto | Nota | Peso en la programación |
|---|---|---|---|
| 2.b | Uso de MySQL como gestor independiente | 8,25 | 8 (RA2) |
| 2.e | Definición de la estructura de la base de datos | 10,00 | 8 (RA2) |
| 2.g | Objetos que almacenan el resultado de las consultas | 8,65 | 8 (RA2) |

Nota: la media aritmética de 8,25, 10,00 y 8,65 es 8,97; la corrección indica 9,00.

Puntos perdidos: I1 conexión (−0,60), I3 recursos y tablas no disponibles (−0,25), I9 protección del borrado (−0,50, puntuó 0), I12 calidad y diagrama (−0,40), 2.g I6 recuperación de trabajos (−1,35).

## Lecciones para la skill

Requisitos accionables sacados solo de esta corrección.

1. **Comprobar el historial antes del primer borrado.** Revisar toda la cadena (también el modelo en cascada, no solo la capa de datos). Si hay trabajos asociados, cancelar y decirlo.
2. **Si la comprobación falla, también cancelar**, con un mensaje distinto ("no se pudo comprobar el historial"). Un error nunca equivale a "no tiene trabajos".
3. **No presentar un error como resultado válido.** Nada de lista vacía, cero o `false` cuando la consulta ha fallado: el fallo debe llegar al que llama.
4. **Fallo de conexión:** detener el arranque o permitir reintentar antes de habilitar operaciones. Nada de devolver `null` y anunciar "Modelo comenzado".
5. **Confirmar una escritura solo si se ha guardado.**
6. **Listados tolerantes a fallos:** si falta una tabla relacionada, mostrar igualmente los datos propios (tipo, fecha, DNI, matrícula) e indicar qué detalle no se pudo recuperar. No depender de un `JOIN` obligatorio.
7. **Usar la versión que pide el enunciado:** si dice "la última", comprobarla antes de entregar.
8. **Ajustarse al diagrama de clases:** los métodos añadidos (`tieneTrabajos`, `getTrabajo(ResultSet)`) restaron puntos.
9. **Probar como prueba el profesor:** borrar tablas en una copia de la base de datos y repetir arranque, listados, estadísticas y bajas. Caso concreto: intentar borrar a Patricio y comprobar que siguen los 2 clientes y los 4 trabajos.
10. **Mantener lo que ya puntúa al máximo:** `PreparedStatement` en todo, `try-with-resources`, singleton, claves foráneas, modificaciones parciales que conservan el resto de campos y horas/material acumulados.

## Texto original íntegro

```text
Muy buenas, Iván:

Tu aplicación recupera revisiones y trabajos mecánicos y conserva las horas, el material y la fecha de cierre de un trabajo. La mejora más importante está en la baja de clientes y vehículos. Has escrito una comprobación para proteger su historial, pero el modelo elimina los trabajos antes de llegar a esa comprobación.

CE 2.b · Uso de MySQL como gestor independiente
CE	Indicador	Aspecto evaluado y resultado	Puntuación máxima	Puntuación obtenida
Total del CE 2.b	10,00	8,25
2.b	I1. Conexión inicial	Has declarado la dependencia en Gradle y has implementado la apertura de la conexión.
No has tenido presente:
Gradle fija Connector/J 8.4.0. El enunciado pedía la última versión disponible y antes de la entrega ya se habían publicado versiones posteriores.
Cuando falló la conexión, establecerConexion() imprimió el error y devolvió null. El modelo anunció «Modelo comenzado» y la consulta de clientes lanzó una NullPointerException. Tras el primer fallo, la aplicación debía detener el arranque o permitir un reintento antes de habilitar operaciones.
1,25	0,65
I2. Selección de la fuente de datos	La fábrica proporciona los tres gestores MySQL. En Main se comprueba que -fdmysql selecciona MySQL y que el arranque sin indicar fuente selecciona JSON.	1,00	1,00
I3. Recursos JDBC y tablas no disponibles	Los gestores aplican el patrón singleton y cierran las sentencias y los resultados con try-with-resources. Al faltar clientes, todavía se pudieron listar los cuatro vehículos.
Sin embargo, cuando falla la consulta de trabajos, el gestor imprime la excepción SQL y devuelve una lista vacía. El método de estadísticas interpreta esa lista como una consulta completada: para marzo de 2024 devolvió cero revisiones y cero mecánicos, aunque había dos de cada tipo. Debía comunicar que no había podido obtener el recuento. El descuento corresponde a presentar como válido un resultado que procede de un error.	1,00	0,75
I4. Escritura de clientes	Se dio de alta a Ana Ruiz, se cambió únicamente su teléfono y después únicamente su nombre. La búsqueda posterior devolvió ambos cambios con el mismo DNI. La baja del cliente sin trabajos se completó.	1,25	1,25
I5. Escritura de vehículos	Se insertó un Seat Ibiza, se recuperó por matrícula y se eliminó cuando carecía de trabajos asociados.	0,75	0,75
I6. Borrado de trabajos	Se dio de alta un trabajo mecánico de prueba y se borró. El total volvió a los cuatro trabajos iniciales. La sentencia de borrado identifica el registro mediante cliente, vehículo y fecha de inicio.	0,25	0,25
I7. Actualización de trabajos	Al mecánico abierto, que tenía 125 € de material, se le añadieron primero 2 horas, después otras 3 y finalmente 10 € de material. Una nueva consulta tras el cierre recuperó 5 horas, 135 € y la fecha de fin 20/03/2024.	1,50	1,50
I9. Protección del borrado	Las dos situaciones en las que debías cancelar la baja permitieron continuar:
Había trabajos asociados. En ModeloCascada.borrar eliminas primero los trabajos del cliente o vehículo. Cuando el gestor comprueba el historial, el recuento ya da cero. Al borrar a Patricio desaparecieron el cliente, su revisión cerrada y su mecánico abierto. La baja de un vehículo eliminó también su revisión cerrada.
Era imposible comprobar el historial. Al retirar la tabla trabajos, tieneTrabajos devolvió false tras el error del recuento. La aplicación permitió borrar tanto al cliente como al vehículo.
En el primer caso debías informar de que existían trabajos asociados. En el segundo, de que no se pudo comprobar el historial. En ambos casos debías cancelar la operación antes del primer borrado.	0,50	0,00
I10. Sentencias preparadas	Los tres gestores utilizan PreparedStatement en lecturas y escrituras. Los valores variables se enlazan mediante parámetros. Los fragmentos WHERE añadidos a la consulta base son fijos.	1,50	1,50
I12. Calidad del código y ajuste al diagrama	El código es legible y la consola utiliza Entrada.
Se han identificado tres métodos adicionales respecto a las clases representadas:
Clientes.tieneTrabajos(Cliente)
Vehiculos.tieneTrabajos(Vehiculo)
Trabajos.getTrabajo(ResultSet)
1,00	0,60
CE 2.e · Definición de la estructura de la base de datos
CE	Indicador	Aspecto evaluado y resultado	Puntuación máxima	Puntuación obtenida
Total del CE 2.e	10,00	10,00
2.e	I6. Estructura de los trabajos	La tabla trabajos representa las revisiones y los trabajos mecánicos. Incluye el tipo, las fechas, las horas, el importe del material y los campos que identifican al cliente y al vehículo.	3,25	3,25
I9. Relaciones entre tablas	El esquema define las claves foráneas que relacionan cada trabajo con el DNI del cliente y con la matrícula del vehículo.	6,75	6,75
CE 2.g · Objetos destinados a almacenar el resultado de las consultas
CE	Indicador	Aspecto evaluado y resultado	Puntuación máxima	Puntuación obtenida
Total del CE 2.g	10,00	8,65
2.g	I4. Recuperación de clientes	Se recuperaron los dos clientes iniciales. La búsqueda por DNI reconstruye el objeto Cliente con su nombre, DNI y teléfono.	1,50	1,50
I5. Recuperación de vehículos	Se recuperaron los cuatro vehículos iniciales y se comprobó la búsqueda por matrícula del vehículo de prueba.	1,50	1,50
I6. Recuperación de revisiones y trabajos mecánicos	Reconstruyes los cuatro trabajos con sus subtipos y sus datos cuando están disponibles las tres tablas.
En Trabajos.java, CONSULTA_BASE une obligatoriamente trabajos, clientes y vehiculos. Se retiró primero clientes y, en una prueba independiente, vehiculos. En ambos casos desaparecieron del listado los cuatro trabajos, aunque sus filas seguían almacenadas. Debían seguir mostrándose el tipo, la fecha, el DNI y la matrícula que ya constan en trabajos, indicando qué detalles relacionados no se podían recuperar.	2,75	1,40
I8. Filtros y estadísticas mensuales	Con el esquema completo, el filtro por el primer cliente recuperó dos trabajos y el filtro por su primer vehículo recuperó uno. El recuento de marzo de 2024 devolvió dos revisiones y dos trabajos mecánicos.	4,25	4,25
Calificación por criterio de evaluación
Criterio	Calificación sobre 10
Calificación final · Media de los tres CE	9,00 / 10
CE 2.b · Uso de MySQL	8,25
CE 2.e · Estructura de la base de datos	10,00
CE 2.g · Objetos que almacenan el resultado de las consultas	8,65
Lo que has hecho bien
Al modificar solo el teléfono y después solo el nombre, conservaste el DNI y los datos de las dos modificaciones.
Al añadir horas y material acumulaste los valores anteriores. Una nueva consulta devolvió las 5 horas y los 135 € esperados.
Con las tres tablas disponibles, reconstruiste ambos tipos de trabajo y obtuviste el recuento mensual correcto.
Aspectos a mejorar
Protege el historial antes de ejecutar el primer borrado. Revisa ModeloCascada.java, líneas 103–119. Empieza por comprobar los trabajos asociados. Si existe alguno o falla la comprobación, cancela la baja y explica cuál de las dos situaciones se ha producido.
Comunica los fallos al controlador. En MySQL.java, líneas 19–30, el error de conexión debe llegar hasta quien decide si se abre la vista. Aplica la misma idea a las escrituras para que el menú confirme un cambio únicamente cuando se haya guardado.
Separa los datos propios del trabajo de sus detalles relacionados. Recupera primero los campos de trabajos y completa después la información del cliente y del vehículo cuando sus tablas estén disponibles.
Ánimo, Iván. Para comprobar la primera mejora, parte de los dos clientes y los cuatro trabajos iniciales e intenta borrar a Patricio. Después del aviso deben seguir apareciendo los dos clientes y los cuatro trabajos. Repite la baja sin la tabla trabajos en una copia de la base de datos y comprueba que Patricio también se conserva.
```
