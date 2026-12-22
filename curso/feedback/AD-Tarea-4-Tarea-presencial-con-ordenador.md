# Corrección: AD Tarea 4: Tarea presencial con ordenador (GestorTienda)

| Campo | Valor |
|---|---|
| Módulo | Acceso a Datos (AD) |
| Tarea | Tarea 4: Tarea presencial con ordenador, GestorTienda (JSON, XML, JDBC, transacciones) |
| Profesor | Andrés Rubio del Río |
| Fecha de recepción | 2026-12-22 |
| Nota final | **8,15 / 10** |

Identificación comprobada contra el proyecto local `GestorTienda_MartinMolinaIvan` (su README lo llama "Examen 1.er trimestre"): coinciden las clases `Clientes`, `DetCompras` y `ResultadoDetCompra`, el método `añadir()`, el `STOCK >= ?` y la generación de `clientes.xml` en la raíz. El texto de la corrección no nombra la tarea.

## Calificaciones por CE

| CE | Aspecto | Nota | Peso en la programación |
|---|---|---|---|
| 1.d | Almacenamiento en ficheros JSON | 9,00 | 17 (RA1) |
| 1.e | Conversión de JSON a XML | 7,75 | 17 (RA1) |
| 1.g | Pruebas y documentación | 4,25 | 17 (RA1) |
| 2.f | Modificación de la base de datos | 9,75 | 7 (RA2) |
| 2.h | Liberación de recursos | 10,00 | 11 (RA2; figura como 2i en las tablas de ponderación) |

La nota de la tarea es la media aritmética: (9,00 + 7,75 + 4,25 + 9,75 + 10,00) / 5 = 8,15. En la evaluación cada CE cuenta con su peso de la programación, y 1.g es de los que más pesan.

Puntos perdidos: D1 modelo y validación (−1,00), E5 ruta del XML (−0,25), E6 validación en la conversión (−2,00), G2 documentación (−2,25), G3 nombres y ubicación de métodos (−1,00), G6 menú (−1,50), G7 excepciones (−1,00), F7 transacciones (−0,25).

## Lecciones para la skill

Requisitos accionables sacados solo de esta corrección.

1. **Crear las clases del modelo** (entidades) con atributos encapsulados, constructores y setters que validen y lancen excepciones. No usar `Map<String, Object>` en su lugar.
2. **Validar lo que se lee de ficheros:** `JsonNode` acepta códigos negativos o en texto sin protestar. Deserializar a las clases del modelo y aprovechar sus validaciones.
3. **Distinguir fichero vacío de colección vacía:** 0 bytes es un error; `[]` es válido.
4. **Rutas exactas del enunciado:** `datos/clientes.xml`, no `clientes.xml` en la raíz.
5. **Nombres y ubicación exactos de los métodos:** en la clase que diga el enunciado (aquí la principal) y con su nombre (`insertarDetalleCompra()`). Sin `ñ` en identificadores.
6. **Menú real:** elegir operación, introducir datos y repetir sin tocar el código. Una secuencia fija de pruebas puntuó 0.
7. **Documentar el código:** finalidad, parámetros, valores devueltos, errores y decisiones (sobre todo en las transacciones). Un README y mensajes por pantalla no bastan.
8. **Excepciones dentro de los métodos exigidos**, sin `throws` en `main`.
9. **Si falla el `rollback()`,** no reactivar `autoCommit` en el `finally`: cerrar esa conexión y no reutilizarla.
10. **Probar con sentido:** verificar la condición previa (que el registro exista antes de probar un duplicado), comprobar el estado de la base de datos tras cada operación y probar ficheros incorrectos.
11. **Mantener lo que ya puntúa al máximo:** `PreparedStatement`, comprobar filas afectadas, `commit` solo tras completar todo y avisar del éxito después, `STOCK >= ?`, `try-with-resources` + `finally`, y pedir confirmación antes de sobrescribir.

## Texto original íntegro

```text
Muy buenas, Iván.

Has realizado una buena tarea, en la que destaca especialmente el trabajo desarrollado en el acceso a la base de datos mediante JDBC, la gestión de las transacciones, el control de las operaciones de inserción y actualización y la liberación de los recursos utilizados.

También has conseguido realizar correctamente la exportación de los clientes a JSON y su posterior conversión a XML, conservando la información almacenada en la base de datos.

Sin embargo, hay algunos aspectos importantes que debes mejorar, especialmente la implementación de las clases del modelo, la validación de la información contenida en los ficheros, la documentación del código y el cumplimiento de determinados requisitos establecidos en el enunciado.

A continuación, puedes consultar la puntuación obtenida en cada uno de los indicadores evaluados.

CE 1.d — Almacenamiento de información en ficheros JSON
Indicador	Puntuación máxima	Puntuación obtenida	Observaciones
D1. Implementación de las clases del modelo y validación de datos	3,00	2,00	
No has implementado las clases del modelo solicitadas, con sus correspondientes atributos, constructores, métodos de acceso, validaciones y lanzamiento de excepciones. Además, has creado una clase en un paquete dominio que no contemplas ninguna validación.

Para almacenar la información de los clientes utilizas una colección de objetos Map<String, Object>.

La clase ResultadoDetCompra permite representar el resultado de una operación, pero siguen faltando las entidades del modelo y sus validaciones.

D2. Recuperación y serialización de los clientes	2,00	2,00	Utilizas correctamente una consulta preparada para recuperar los clientes, almacenas los registros en una colección y empleas Jackson para generar el fichero JSON.
D3. Integridad de los datos almacenados	1,00	1,00	Se ha comprobado que los 12 clientes y sus 60 valores coinciden con la información de la base de datos. Conservas correctamente los teléfonos nulos, los ceros iniciales de los teléfonos y el campo numcompras.
D4. Nombre, ubicación y generación del fichero	0,50	0,50	Generas correctamente el fichero datos/clientes.json, compruebas la existencia del directorio, lo creas cuando es necesario y permites sustituir el fichero anterior.
D5. Confirmación de la exportación	0,50	0,50	Preguntas al usuario si desea exportar los datos y respetas su decisión. Se ha comprobado que, al responder negativamente, el fichero existente conserva su contenido.
D6. Tratamiento de excepciones durante la generación del JSON	3,00	3,00	Realizas un tratamiento adecuado de los errores de escritura, serialización, mapeo y entrada y salida. Compruebas la creación del directorio, muestras las causas de los errores y evitas anunciar una exportación satisfactoria cuando se produce un fallo.
TOTAL CE 1.d	10,00	9,00	 
CE 1.e — Conversión de información de JSON a XML
Indicador	Puntuación máxima	Puntuación obtenida	Observaciones
E1. Lectura del fichero de origen	0,50	0,50	Recuperas correctamente el fichero datos/clientes.json desde el disco y permites realizar la conversión independientemente de la generación del JSON.
E2. Interpretación del contenido JSON	1,00	1,00	Utilizas ObjectMapper y readTree() para interpretar el contenido del fichero. Contemplas tanto una colección directa como una estructura que contiene la propiedad cliente.
E3. Generación y estructura del XML	1,00	1,00	Empleas correctamente XmlMapper y generas un documento XML bien formado, con un elemento raíz clientes y un elemento cliente por cada registro.
E4. Conservación de la información	1,00	1,00	Se ha comprobado que los 12 clientes y sus 60 campos se conservan durante la conversión. También gestionas correctamente los caracteres especiales y los teléfonos sin valor.
E5. Nombre y ubicación del XML	0,50	0,25	Generas y sustituyes correctamente el fichero clientes.xml. Sin embargo, lo almacenas en el directorio raíz del proyecto y debería encontrarse en datos/clientes.xml.
E6. Tratamiento de excepciones durante la conversión	6,00	4,00	
Has contemplado correctamente diferentes errores relacionados con la existencia del fichero, los permisos, la sintaxis del JSON y la generación del XML.

Sin embargo, utilizar JsonNode sin realizar validaciones adicionales provoca que aceptes información incorrecta.

TOTAL CE 1.e	10,00	7,75	 
CE 1.g — Pruebas y documentación de la aplicación
Indicador	Puntuación máxima	Puntuación obtenida	Observaciones
G1. Creación y configuración del proyecto Gradle	1,00	1,00	El proyecto Gradle tiene el nombre solicitado, incluye las dependencias necesarias y se ha compilado correctamente.
G2. Documentación del código fuente	2,50	0,25	Incluyes un README con instrucciones de ejecución e identificas algunos bloques mediante mensajes por pantalla. Sin embargo, falta documentación sobre la finalidad de los métodos, sus parámetros, valores devueltos, decisiones de implementación y tratamiento de errores. 
G3. Organización y nomenclatura de los métodos	1,50	0,50	
La separación de las operaciones en diferentes métodos auxiliares facilita la lectura del código.

Sin embargo, los métodos solicitados se encuentran en las clases Clientes y DetCompras, cuando debían encontrarse en la clase principal. Además, utilizas el nombre añadir() en lugar de insertarDetalleCompra(). El nombre del método también es incorrecto. No puedes usar una ñ como parte de un identificador.

G6. Menú e interacción con el usuario	1,50	0,00	Muestras los resultados de las operaciones y gestionas la respuesta del usuario durante la exportación. Sin embargo, la aplicación ejecuta una secuencia fija de pruebas, sin permitir seleccionar libremente las operaciones, introducir los datos correspondientes y repetirlas mediante un menú.
G7. Tratamiento de excepciones en los métodos y en la clase principal	3,50	2,50	Gestionas adecuadamente las excepciones en las diferentes operaciones, diferencias numerosas causas de error, controlas la ausencia de entrada y no declaras throws en main. La pérdida de puntuación corresponde a que el tratamiento de las operaciones exigidas se encuentra fuera de los métodos solicitados en la clase principal.
TOTAL CE 1.g	10,00	4,25	 
CE 2.f — Modificación de la información almacenada en la base de datos
Indicador	Puntuación máxima	Puntuación obtenida	Observaciones
F1. Cálculo y actualización del número de compras	1,50	1,50	Calculas correctamente el número de compras y actualizas únicamente el cliente indicado. Se ha comprobado que el cliente 1 queda con 3 compras, que un cliente sin compras se actualiza a cero y que detectas clientes inexistentes.
F2. Inserción del detalle de compra	1,75	1,75	Realizas correctamente la inserción mediante una consulta preparada y compruebas que executeUpdate() haya afectado exactamente a una fila.
F3. Comprobación de la existencia de la compra y del producto	0,75	0,75	Compruebas ambas referencias antes de realizar la inserción e informas correctamente de cuál de ellas no existe.
F5. Validación de unidades y disponibilidad de stock	1,00	1,00	Rechazas cantidades negativas y cero, productos agotados y cantidades superiores a las disponibles. También permites adquirir exactamente todas las unidades restantes.
F6. Actualización del stock	1,00	1,00	Actualizas correctamente el stock, compruebas que se haya modificado una única fila e incluyes la condición STOCK >= ? en el UPDATE. Es una buena decisión para evitar descontar más unidades de las disponibles.
F7. Implementación y gestión de transacciones	3,00	2,75	
Desactivas autoCommit, utilizas la misma conexión, compruebas las filas afectadas y confirmas la transacción únicamente después de completar correctamente ambas modificaciones.

Se ha provocado un error durante la actualización del stock del producto 205. Tu aplicación ha deshecho correctamente la inserción, conservando las cuatro unidades disponibles y recuperando el estado inicial de autoCommit.

Únicamente debes mejorar una situación. Si el propio rollback() falla, muestras el error, pero posteriormente intentas restablecer autoCommit en el bloque finally.

Si quedan cambios pendientes, volver a activar autoCommit podría confirmarlos. En esta situación debes evitar reutilizar esa conexión y cerrarla de forma segura.

F8. Gestión de excepciones y comunicación del resultado	1,00	1,00	Diferencias correctamente los registros inexistentes, las restricciones de integridad, los duplicados, la falta de stock y los errores de acceso a la base de datos. Informas del éxito después de confirmar la transacción.
TOTAL CE 2.f	10,00	9,75	 
CE 2.h — Liberación de los objetos una vez finalizada su función
Indicador	Puntuación máxima	Puntuación obtenida	Observaciones
H1. Implementación de la clase MySQL	3,00	3,00	Has implementado correctamente la clase MySQL, respetando los nombres de la clase y de los métodos exigidos. Centralizas la gestión de la conexión, compruebas su estado, permites reutilizarla mientras permanece abierta y contemplas los posibles errores de conexión.
H2. Cierre de los objetos Connection	1,50	1,50	Utilizas una conexión compartida y garantizas su cierre mediante el bloque finally de la clase principal.
H3. Cierre de los objetos PreparedStatement	1,50	1,50	Las ocho sentencias preparadas utilizadas en la aplicación están correctamente protegidas mediante bloques try-with-resources.
H4. Cierre de los objetos ResultSet	1,50	1,50	Los cinco puntos de creación de objetos ResultSet cuentan con cierre automático mediante try-with-resources.
H5. Liberación de recursos ante excepciones y salidas anticipadas	2,00	2,00	La utilización de try-with-resources y finally permite liberar los recursos incluso cuando se producen excepciones o se abandona anticipadamente un método mediante return.
H6. Orden y momento de liberación de los recursos	0,50	0,50	Los recursos se liberan en el orden adecuado. En el listado de clientes cierras el ResultSet y el PreparedStatement antes de solicitar al usuario la confirmación de la exportación.
TOTAL CE 2.h	10,00	10,00	 
Resumen de calificaciones
Criterio de evaluación	Calificación máxima	Calificación obtenida
CE 1.d. Almacenamiento en JSON	10,00	9,00
CE 1.e. Conversión de JSON a XML	10,00	7,75
CE 1.g. Pruebas y documentación	10,00	4,25
CE 2.f. Modificación de la base de datos	10,00	9,75
CE 2.h. Liberación de recursos	10,00	10,00
CALIFICACIÓN FINAL DE LA TAREA	10,00	8,15
Cálculo de la calificación final
(9,00 + 7,75 + 4,25 + 9,75 + 10,00) / 5 = 8,15
Aspectos a mejorar
Implementa las clases del modelo. Es uno de los aspectos más importantes de la tarea. Debes crear las clases correspondientes a las entidades, encapsular sus atributos e implementar constructores y setters que lancen excepciones cuando los datos recibidos sean incorrectos.
Valida la información recuperada del JSON. Cuando utilizas JsonNode, Jackson puede interpretar un código de cliente negativo o un código representado mediante texto sin producir ninguna excepción. Una alternativa sería deserializar la información utilizando las clases del modelo y aprovechar sus validaciones.
Diferencia un fichero vacío de una colección vacía. Un fichero de cero bytes carece de contenido JSON válido. Sin embargo, [] representa una colección válida que contiene cero elementos. Tu aplicación debe distinguir ambas situaciones.
Respeta los requisitos del enunciado. Presta especial atención a los nombres de los métodos, la clase en la que deben encontrarse y las rutas de los ficheros generados.
Permite que el usuario seleccione las operaciones. Implementa un menú que permita ejecutar las diferentes funcionalidades, solicitar los datos necesarios y repetir las operaciones sin modificar el código fuente.
Mejora la documentación. Documenta la finalidad de los métodos, sus parámetros, valores devueltos y posibles errores. Resultaría especialmente interesante que explicaras las decisiones adoptadas en la gestión de las transacciones.
Comprueba los resultados de las pruebas. Antes de preparar un caso de error por duplicidad, asegúrate de que el registro ya existe. Comprueba también el estado de la base de datos después de cada operación y realiza pruebas con ficheros incorrectos.
Completa la gestión de las transacciones. Si se produce una excepción durante el propio rollback(), evita reactivar automáticamente autoCommit sobre una conexión cuyo estado ya no puedes garantizar.
Aspectos positivos
Has configurado correctamente el proyecto Gradle y sus dependencias.
Has utilizado consultas preparadas en todas las operaciones de acceso a la base de datos.
Has recuperado y exportado correctamente toda la información de los clientes, incluido el número de compras.
Has conservado la información durante la conversión de JSON a XML.
Has realizado una buena gestión de las excepciones relacionadas con la escritura del JSON.
Has controlado correctamente la existencia de compras y productos, las duplicidades y la disponibilidad de stock.
Has comprobado las filas afectadas por las operaciones de inserción y actualización.
Has utilizado una condición adicional en el UPDATE para impedir que se descuenten más unidades de las disponibles.
Has implementado correctamente la confirmación y cancelación de las transacciones ante los errores comprobados.
Has realizado una excelente gestión de los recursos JDBC utilizando try-with-resources y finally.
Has incluido diferentes pruebas de funcionamiento y situaciones de error en la clase principal.
¡Enhorabuena por el trabajo realizado, Iván!

Has demostrado un dominio muy bueno de las operaciones de acceso y modificación de bases de datos mediante JDBC. Quiero destacar especialmente tu trabajo con las transacciones, la comprobación de las filas afectadas y la liberación de los recursos. Son aspectos fundamentales en el desarrollo de aplicaciones que trabajan con información persistente.

La ausencia de las clases del modelo y de sus correspondientes validaciones ha supuesto una pérdida importante de puntuación. Estoy convencido de que, prestando más atención a estos requisitos y mejorando la documentación y las pruebas, puedes conseguir una calificación excelente.

¡Muy buen trabajo! Sigue así y cuida esos detalles que te permitirán alcanzar el sobresaliente.
```
