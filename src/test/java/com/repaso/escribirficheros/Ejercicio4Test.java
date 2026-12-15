package com.repaso.escribirficheros;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

@DisplayName("Ejercicio 4: guardar un CSV")
class Ejercicio4Test {

    @TempDir
    Path dir;

    private final EscritorFicheros escritor = new EscritorFicheros();

    @Test
    @DisplayName("Escribe la cabecera y una línea por usuario")
    void escribe() throws IOException {
        Path f = dir.resolve("usuarios.csv");
        escritor.guardarCsv(f, List.of(
                new Usuario("Ana", "ana@mail.com", 30),
                new Usuario("Luis", "luis@mail.com", 25)));

        assertThat(Files.readAllLines(f)).containsExactly(
                "nombre,email,edad",
                "Ana,ana@mail.com,30",
                "Luis,luis@mail.com,25");
    }

    @Test
    @DisplayName("Con una lista vacía escribe solo la cabecera")
    void listaVacia() throws IOException {
        Path f = dir.resolve("vacio.csv");
        escritor.guardarCsv(f, List.of());
        assertThat(Files.readAllLines(f)).containsExactly("nombre,email,edad");
    }

    @Test
    @DisplayName("Crea las carpetas intermedias")
    void creaCarpetas() throws IOException {
        Path f = dir.resolve("salida").resolve("datos").resolve("usuarios.csv");
        escritor.guardarCsv(f, List.of(new Usuario("Ana", "ana@mail.com", 30)));
        assertThat(f).exists();
        assertThat(Files.readAllLines(f)).hasSize(2);
    }

    @Test
    @DisplayName("Sobrescribe un CSV anterior")
    void sobrescribe() throws IOException {
        Path f = dir.resolve("usuarios.csv");
        escritor.guardarCsv(f, List.of(new Usuario("A", "a@a", 1), new Usuario("B", "b@b", 2)));
        escritor.guardarCsv(f, List.of(new Usuario("C", "c@c", 3)));
        assertThat(Files.readAllLines(f)).containsExactly("nombre,email,edad", "C,c@c,3");
    }
}
