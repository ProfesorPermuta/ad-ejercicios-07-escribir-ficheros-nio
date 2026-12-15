package com.repaso.escribirficheros;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Escribe aquí tu código. Sustituye cada "throw new UnsupportedOperationException".
 * Usa SOLO java.nio.file (Files, Path, StandardOpenOption...), no java.io.File.
 */
public class EscritorFicheros {

    /**
     * Ejercicio 1: escribe el texto en el fichero.
     * - Si el fichero existe, lo SOBRESCRIBE.
     * - Si las carpetas intermedias no existen, las crea.
     * (Cuidado: ruta.getParent() puede ser null si la ruta es solo un nombre.)
     */
    public void guardarTexto(Path ruta, String texto) throws IOException {
        throw new UnsupportedOperationException("TODO Ejercicio 1");
    }

    /**
     * Ejercicio 2: añade una línea AL FINAL del fichero, sin borrar lo anterior.
     * Si el fichero no existe, lo crea. Cada llamada deja la línea terminada en salto de línea.
     */
    public void anadirLinea(Path ruta, String linea) throws IOException {
        throw new UnsupportedOperationException("TODO Ejercicio 2");
    }

    /**
     * Ejercicio 3: crea el fichero con ese contenido SOLO si no existe.
     * Devuelve true si lo ha creado; false si ya existía (y entonces NO se modifica).
     * Hazlo con la opción CREATE_NEW y capturando FileAlreadyExistsException
     * (no uses Files.exists).
     */
    public boolean crearSiNoExiste(Path ruta, String texto) throws IOException {
        throw new UnsupportedOperationException("TODO Ejercicio 3");
    }

    /**
     * Ejercicio 4: guarda los usuarios como CSV (separador ","):
     *   nombre,email,edad
     *   Ana,ana@mail.com,30
     * Crea las carpetas intermedias si no existen.
     */
    public void guardarCsv(Path ruta, List<Usuario> usuarios) throws IOException {
        throw new UnsupportedOperationException("TODO Ejercicio 4");
    }

    /** Ejercicio 5: guarda el texto en ISO-8859-1 (la 'ñ' ocupa 1 byte, no 2). */
    public void guardarLatin1(Path ruta, String texto) throws IOException {
        throw new UnsupportedOperationException("TODO Ejercicio 5");
    }

    /**
     * Ejercicio 6: mueve el fichero a la carpeta de respaldo.
     * - Crea la carpeta de respaldo si no existe.
     * - El fichero conserva su nombre. Si ya hay uno con ese nombre en la carpeta, lo reemplaza.
     * - El original desaparece.
     * - Devuelve la ruta nueva.
     */
    public Path moverARespaldo(Path origen, Path carpetaRespaldo) throws IOException {
        throw new UnsupportedOperationException("TODO Ejercicio 6");
    }

    /** Ejercicio 6: borra el fichero si existe. Devuelve true si lo ha borrado, false si no existía. */
    public boolean borrar(Path ruta) throws IOException {
        throw new UnsupportedOperationException("TODO Ejercicio 6");
    }
}
