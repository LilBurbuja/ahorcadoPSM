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
    
    @Test
    public void testLetrasAcertadas() {

        String[] palabras = {"AHORCADO"};

        Ahorcado juego = new Ahorcado(palabras);

        juego.probarLetra('H');
        assertEquals("_H______", juego.getProgreso());

        juego.probarLetra('A');
        assertEquals("AH___A__", juego.getProgreso());

        juego.probarLetra('O');
        assertEquals("AHO__A_O", juego.getProgreso());
    }
}