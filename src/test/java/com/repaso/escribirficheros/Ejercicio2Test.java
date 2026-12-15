package com.repaso.escribirficheros;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

@DisplayName("Ejercicio 2: añadir al final (APPEND)")
class Ejercicio2Test {

    @TempDir
    Path dir;

    private final EscritorFicheros escritor = new EscritorFicheros();

    @Test
    @DisplayName("Si el fichero no existe, lo crea con la línea")
    void creaSiNoExiste() throws IOException {
        Path f = dir.resolve("log.txt");
        escritor.anadirLinea(f, "primera");
        assertThat(Files.readAllLines(f)).containsExactly("primera");
    }

    @Test
    @DisplayName("Varias llamadas acumulan las líneas en orden")
    void acumula() throws IOException {
        Path f = dir.resolve("log.txt");
        escritor.anadirLinea(f, "uno");
        escritor.anadirLinea(f, "dos");
        escritor.anadirLinea(f, "tres");
        assertThat(Files.readAllLines(f)).containsExactly("uno", "dos", "tres");
    }

    @Test
    @DisplayName("No borra el contenido que ya tenía el fichero")
    void respetaLoAnterior() throws IOException {
        Path f = Files.writeString(dir.resolve("log.txt"), "antiguo\n");
        escritor.anadirLinea(f, "nuevo");
        assertThat(Files.readAllLines(f)).containsExactly("antiguo", "nuevo");
    }
}
