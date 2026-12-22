# Comentarios del profesor — Tareas AD anteriores

Notas y observaciones recibidas sobre las tareas de Acceso a Datos del primer trimestre, para tenerlas en cuenta en entregas posteriores.

## Notas

| Tarea | Nota | Desglose CE |
| --- | --- | --- |
| Tarea 1: Ficheros de acceso aleatorio | **4,38** | CE 1.a: 5,00 / CE 1.f: 3,75 |
| Tarea 2: Tarea Online AD01 | **6,25** | CE 1.c: 8,00 / CE 1.f: 4,50 |
| [Tarea 3: Tarea Online AD02](../curso/feedback/AD-Tarea-3-Tarea-Online-AD02.md) | **9,00** | CE 2.b: 8,25 / CE 2.e: 10,00 / CE 2.g: 8,65 |
| [Tarea 4: Tarea presencial con ordenador](../curso/feedback/AD-Tarea-4-Tarea-presencial-con-ordenador.md) | **8,15** | CE 1.d: 9,00 / CE 1.e: 7,75 / CE 1.g: 4,25 / CE 2.f: 9,75 / CE 2.h: 10,00 |

---

## Feedback 1 — Tarea 1: Ficheros de acceso aleatorio

### Aspectos correctos

- Localizar un registro por número funciona correctamente.

### Mejoras señaladas

1. **Comprobar existencia antes de escribir.** Antes de grabar un alta o una modificación, verificar si la posición ya está ocupada (o libre) y actuar en consecuencia.
2. **No sobrescribir un alta repetida.** Si el registro ya existe, no debe sobrescribirse silenciosamente; informar y abortar la operación.
3. **Huecos con guiones.** En posiciones vacías o borradas, representar el contenido con guiones (o el formato pedido en el enunciado), no dejar basura ni datos residuales.
4. **No escribir tras «no existe».** Si se informa de que el registro no existe, no debe realizarse ninguna escritura posterior en esa operación.
5. **Entrada de datos robusta.** Usar la clase `Entrada` (o equivalente) con `nextInt` / `nextLine` de forma coherente, evitando mezclas que dejen el buffer en mal estado.
6. **Validar negativos y textos.** Rechazar números negativos y entradas no numéricas donde se espera un entero; pedir de nuevo o cancelar con mensaje claro.
7. **Fallo al abrir el fichero.** Si la apertura falla, no mostrar el menú ni continuar como si todo estuviera bien; terminar o entrar en un modo restringido.
8. **Fichero dañado — modo diagnóstico.** Si el fichero está corrupto o inconsistente, ofrecer un modo de diagnóstico / restringido en lugar de operar con normalidad y arriesgar más daño.

---

## Feedback 2 — Tarea 2: Tarea Online AD01 (JSON del taller mecánico)

### Aspectos correctos

- Las consultas funcionan correctamente.

### Mejoras señaladas

1. **Jackson tipado con lista de `Trabajo`.** Usar tipado correcto (p. ej. `@JsonTypeInfo` / polimorfismo) para serializar y deserializar la lista de trabajos con sus subtipos.
2. **`fechaFin` nula en trabajos abiertos.** Los trabajos sin cerrar deben persistir `fechaFin` como `null`, no inventar una fecha ni omitir el campo de forma incorrecta.
3. **Propagar fallos de lectura/escritura al controlador.** Si la persistencia falla, el controlador debe enterarse; no mostrar «insertado» (o similar) cuando en realidad no se guardó.
4. **Fechas en modo STRICT (`dd/MM/uuuu`).** Parsear y formatear fechas de forma estricta con el patrón indicado; no aceptar formatos ambiguos o inválidos.
5. **No corromper un JSON dañado al dar de alta.** Si el fichero JSON está mal formado, no sobrescribirlo al intentar un alta; preservar lo existente o fallar de forma controlada.

---

## Lecciones para siguientes tareas

Checklist breve a revisar antes de entregar:

- [ ] Validar existencia / estado **antes** de escribir.
- [ ] Propagar fallos de I/O; confirmar al usuario solo tras un éxito real.
- [ ] Entrada robusta (`Entrada`, reintentos, buffer limpio).
- [ ] Validar datos (negativos, vacíos, fechas en modo strict).
- [ ] Serialización: tipos polimórficos y valores `null` bien tratados.
- [ ] Si el recurso está dañado: modo restringido / no pisar datos.
- [ ] Código ceñido al enunciado y a lo pedido por el profesor, sin florituras innecesarias.
