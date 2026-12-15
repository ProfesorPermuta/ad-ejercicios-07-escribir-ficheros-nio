package com.repaso.escribirficheros;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

@DisplayName("Ejercicio 1: escribir un texto (sobrescribe y crea carpetas)")
class Ejercicio1Test {

    @TempDir
    Path dir;

    private final EscritorFicheros escritor = new EscritorFicheros();

    @Test
    @DisplayName("Crea el fichero con el texto")
    void crea() throws IOException {
        Path f = dir.resolve("a.txt");
        escritor.guardarTexto(f, "hola\nmundo\n");
        assertThat(Files.readString(f)).isEqualTo("hola\nmundo\n");
    }

    @Test
    @DisplayName("Si existe, lo sobrescribe (no lo añade al final)")
    void sobrescribe() throws IOException {
        Path f = dir.resolve("a.txt");
        escritor.guardarTexto(f, "texto largo del principio");
        escritor.guardarTexto(f, "corto");
        assertThat(Files.readString(f)).isEqualTo("corto");
    }

    @Test
    @DisplayName("Crea las carpetas intermedias que falten")
    void creaCarpetas() throws IOException {
        Path f = dir.resolve("datos").resolve("2026").resolve("ventas.txt");
        escritor.guardarTexto(f, "contenido");
        assertThat(f).exists().hasContent("contenido");
    }

    @Test
    @DisplayName("Funciona también si las carpetas ya existen")
    void carpetasYaExisten() throws IOException {
        Path f = dir.resolve("existente").resolve("x.txt");
        Files.createDirectories(f.getParent());
        escritor.guardarTexto(f, "ok");
        assertThat(f).hasContent("ok");
    }
}
