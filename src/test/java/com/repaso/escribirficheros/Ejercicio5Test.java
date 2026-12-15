package com.repaso.escribirficheros;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

@DisplayName("Ejercicio 5: escribir con un charset concreto")
class Ejercicio5Test {

    @TempDir
    Path dir;

    private final EscritorFicheros escritor = new EscritorFicheros();

    @Test
    @DisplayName("En ISO-8859-1 'ñ' ocupa 1 byte: \"año\" son 3 bytes")
    void tamano() throws IOException {
        Path f = dir.resolve("latin1.txt");
        escritor.guardarLatin1(f, "año");
        assertThat(Files.size(f)).isEqualTo(3);
    }

    @Test
    @DisplayName("Los bytes escritos son los de ISO-8859-1")
    void bytes() throws IOException {
        Path f = dir.resolve("latin1.txt");
        escritor.guardarLatin1(f, "Niño");
        assertThat(Files.readAllBytes(f)).isEqualTo("Niño".getBytes(StandardCharsets.ISO_8859_1));
    }

    @Test
    @DisplayName("Releído como ISO-8859-1 recupera el texto original")
    void roundTrip() throws IOException {
        Path f = dir.resolve("latin1.txt");
        escritor.guardarLatin1(f, "Corazón ñandú");
        assertThat(Files.readString(f, StandardCharsets.ISO_8859_1)).isEqualTo("Corazón ñandú");
    }
}
