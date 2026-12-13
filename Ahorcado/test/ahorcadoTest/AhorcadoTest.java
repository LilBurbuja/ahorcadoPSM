package ahorcadoTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import ahorcado.Ahorcado;
import ahorcado.DibujoAhorcado;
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
    
    @Test
    public void testControlFallos() {

        String[] palabras = {"JAVA"};
        Ahorcado juego = new Ahorcado(palabras);
        char[] letras = {'B', 'C', 'D', 'E', 'F', 'G'};
        assertEquals(0, juego.getFallos());
        
        for (int i = 0; i < letras.length; i++) {
            assertFalse(juego.haTerminado());
            juego.probarLetra(letras[i]);
            assertEquals(i + 1, juego.getFallos());
            assertEquals("____", juego.getProgreso());
        }

        assertTrue(juego.haTerminado());
    }
    
    @Test
    public void testDibujoAhorcado() {

        for (int i = 0; i <= 6; i++) {
            String dibujo = DibujoAhorcado.representar(i);
            
            System.out.println("Fallos: " + i);
            System.out.println(dibujo);
            
            assertFalse(dibujo.isEmpty());
            if (i > 0) {
                String anterior = DibujoAhorcado.representar(i - 1);
                assertFalse(dibujo.equals(anterior));
            }
        }
    }
}