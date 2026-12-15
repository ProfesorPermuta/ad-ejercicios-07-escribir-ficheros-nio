package com.repaso.escribirficheros;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

@DisplayName("Ejercicio 3: crear solo si no existe (CREATE_NEW)")
class Ejercicio3Test {

    @TempDir
    Path dir;

    private final EscritorFicheros escritor = new EscritorFicheros();

    @Test
    @DisplayName("Si no existe, lo crea y devuelve true")
    void crea() throws IOException {
        Path f = dir.resolve("unico.txt");
        assertThat(escritor.crearSiNoExiste(f, "primero")).isTrue();
        assertThat(Files.readString(f)).isEqualTo("primero");
    }

    @Test
    @DisplayName("Si ya existe, devuelve false y NO lo modifica")
    void noPisa() throws IOException {
        Path f = Files.writeString(dir.resolve("unico.txt"), "original");
        assertThat(escritor.crearSiNoExiste(f, "intruso")).isFalse();
        assertThat(Files.readString(f)).isEqualTo("original");
    }

    @Test
    @DisplayName("Dos llamadas seguidas: true y luego false")
    void dosLlamadas() throws IOException {
        Path f = dir.resolve("dos.txt");
        assertThat(escritor.crearSiNoExiste(f, "a")).isTrue();
        assertThat(escritor.crearSiNoExiste(f, "b")).isFalse();
        assertThat(Files.readString(f)).isEqualTo("a");
    }
}
