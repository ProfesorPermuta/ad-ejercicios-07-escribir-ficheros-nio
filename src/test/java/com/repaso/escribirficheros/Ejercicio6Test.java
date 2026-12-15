package com.repaso.escribirficheros;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

@DisplayName("Ejercicio 6: mover y borrar")
class Ejercicio6Test {

    @TempDir
    Path dir;

    private final EscritorFicheros escritor = new EscritorFicheros();

    @Test
    @DisplayName("Mueve el fichero a la carpeta de respaldo (que se crea si falta)")
    void mueve() throws IOException {
        Path origen = Files.writeString(dir.resolve("informe.txt"), "datos");
        Path respaldo = dir.resolve("backup").resolve("2026");

        Path nuevo = escritor.moverARespaldo(origen, respaldo);

        assertThat(nuevo).isEqualTo(respaldo.resolve("informe.txt"));
        assertThat(nuevo).hasContent("datos");
        assertThat(origen).doesNotExist();
    }

    @Test
    @DisplayName("Si ya hay un fichero con ese nombre en el respaldo, lo reemplaza")
    void reemplaza() throws IOException {
        Path respaldo = Files.createDirectory(dir.resolve("backup"));
        Files.writeString(respaldo.resolve("informe.txt"), "versión vieja");
        Path origen = Files.writeString(dir.resolve("informe.txt"), "versión nueva");

        escritor.moverARespaldo(origen, respaldo);

        assertThat(respaldo.resolve("informe.txt")).hasContent("versión nueva");
        assertThat(origen).doesNotExist();
    }

    @Test
    @DisplayName("borrar devuelve true si borra el fichero")
    void borra() throws IOException {
        Path f = Files.writeString(dir.resolve("x.txt"), "x");
        assertThat(escritor.borrar(f)).isTrue();
        assertThat(f).doesNotExist();
    }

    @Test
    @DisplayName("borrar devuelve false (sin excepción) si no existía")
    void borraInexistente() throws IOException {
        assertThat(escritor.borrar(dir.resolve("no-existe.txt"))).isFalse();
    }
}
