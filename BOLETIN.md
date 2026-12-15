# Boletín 7: Escribir ficheros con NIO

Repaso teórico: `07-escribir-ficheros-nio.md` (apuntes del curso)

## Cómo trabajar

1. Abre esta carpeta como proyecto Maven (Java 25).
2. Edita **solo** [EscritorFicheros.java](src/main/java/com/repaso/escribirficheros/EscritorFicheros.java). Cada método tiene su ejercicio y ahora lanza `UnsupportedOperationException`.
3. Comprueba tu trabajo:
   ```
   mvn test                          # todos los ejercicios
   mvn test -Dtest=Ejercicio3Test    # solo el ejercicio 3
   ```
4. Un ejercicio está **completo cuando todos los tests de su clase pasan**.

Usa **solo `java.nio.file`**. Los tests escriben en carpetas temporales que se borran solas: no ensucian tu disco.

El modelo ya está hecho: `record Usuario(String nombre, String email, int edad)`.

---

## Ejercicio 1: escribir un texto

`void guardarTexto(Path ruta, String texto)`:

- Crea el fichero con el texto.
- Si ya existe, lo **sobrescribe**.
- Si faltan las carpetas intermedias (`datos/2026/ventas.txt`), las **crea**.

Pistas: `Files.writeString` no crea carpetas; `Files.createDirectories(ruta.getParent())` sí, y no falla si ya existen. Cuidado: `getParent()` es `null` si la ruta es solo un nombre (`"a.txt"`).

---

## Ejercicio 2: añadir al final

`void anadirLinea(Path ruta, String linea)` añade la línea **al final** sin borrar lo anterior. Si el fichero no existe, lo crea. Cada llamada deja la línea terminada en salto de línea, así que varias llamadas producen varias líneas.

Pistas: `StandardOpenOption.CREATE` y `StandardOpenOption.APPEND` **juntas** (con `APPEND` solo falla si el fichero no existe). `System.lineSeparator()`.

---

## Ejercicio 3: crear solo si no existe

`boolean crearSiNoExiste(Path ruta, String texto)`:

- Si el fichero no existe: lo crea con el texto y devuelve `true`.
- Si ya existe: devuelve `false` y **no lo modifica**.

Hazlo con la opción `CREATE_NEW` capturando `FileAlreadyExistsException`. No uses `Files.exists` antes: entre la comprobación y la escritura otro proceso podría crear el fichero.

---

## Ejercicio 4: guardar un CSV

`void guardarCsv(Path ruta, List<Usuario> usuarios)` escribe:

```
nombre,email,edad
Ana,ana@mail.com,30
Luis,luis@mail.com,25
```

- Primera línea: la cabecera. Después, una línea por usuario.
- Con una lista vacía, solo la cabecera.
- Crea las carpetas intermedias y sobrescribe un CSV anterior.

Pistas: construye una `List<String>` y escríbela con `Files.write(ruta, lineas)` (añade un salto tras cada elemento). `String.join(",", ...)` une los campos.

> Lo que escribes aquí lo puedes leer luego con el método del Boletín 6.

---

## Ejercicio 5: escribir con un charset

`void guardarLatin1(Path ruta, String texto)` guarda el texto en **ISO-8859-1**. Con esa codificación `ñ` ocupa 1 byte (en UTF-8 son 2), así que `"año"` ocupa 3 bytes.

Pista: `Files.writeString(ruta, texto, StandardCharsets.ISO_8859_1)`.

---

## Ejercicio 6: mover y borrar

- `Path moverARespaldo(Path origen, Path carpetaRespaldo)`: mueve el fichero a la carpeta de respaldo.
  - Crea la carpeta (y sus padres) si no existe.
  - Conserva el nombre del fichero.
  - Si ya había uno con ese nombre en la carpeta, lo **reemplaza**.
  - El original desaparece.
  - Devuelve la ruta nueva.
- `boolean borrar(Path ruta)`: borra el fichero; `true` si lo borró, `false` si no existía (sin excepción).

Pistas: `Files.move(..., StandardCopyOption.REPLACE_EXISTING)`, `origen.getFileName()`, `Path.resolve`, `Files.deleteIfExists`.
