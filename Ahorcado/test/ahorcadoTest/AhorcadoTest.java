package ahorcadoTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import ahorcado.Ahorcado;

public class AhorcadoTest {

    @Test
    public void testPalabraOculta() {

        String[] palabras = {"TECLADO"};

        Ahorcado juego = new Ahorcado(palabras);

        assertEquals("_______", juego.getProgreso());
    }
}