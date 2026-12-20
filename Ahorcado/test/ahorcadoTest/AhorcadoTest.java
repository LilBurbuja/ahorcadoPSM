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
    
    @Test
    public void testVictoria() {

        String[] palabras = {"JAVA"};
        Ahorcado juego = new Ahorcado(palabras);
        juego.probarLetra('J');
        juego.probarLetra('A');
        assertFalse(juego.haGanado());
        assertFalse(juego.haTerminado());

        juego.probarLetra('V');
        assertTrue(juego.haGanado());
        assertTrue(juego.haTerminado());

        assertEquals("JAVA", juego.getProgreso());
        assertEquals(0, juego.getFallos());
    }
    
    @Test
    public void testDerrota() {
        String[] palabras = {"JAVA"};
        Ahorcado juego = new Ahorcado(palabras);
        juego.probarLetra('B');
        juego.probarLetra('C');
        juego.probarLetra('D');
        juego.probarLetra('E');
        juego.probarLetra('F');
        assertFalse(juego.haTerminado());
        assertEquals(5, juego.getFallos());

        juego.probarLetra('G');
        assertTrue(juego.haTerminado());
        assertFalse(juego.haGanado());

        assertEquals(6, juego.getFallos());
        assertEquals("____", juego.getProgreso());
    }
    
    @Test
    public void testLetraFallidaRepetida() {
        Ahorcado juego = new Ahorcado("CASA");
        juego.probarLetra('B');
        juego.probarLetra('B');
        assertEquals(1, juego.getFallos());
        assertEquals("____", juego.getProgreso());
    }
    
    @Test
    public void testLetraAcertadaRepetida() {
        Ahorcado juego = new Ahorcado("CASA");
        juego.probarLetra('A');
        juego.probarLetra('A');
        assertEquals(0, juego.getFallos());
        assertEquals("_A_A", juego.getProgreso());
    }
    
    @Test
    public void testReinicioLetrasUsadas() {
        Ahorcado partida1 = new Ahorcado("CASA");
        partida1.probarLetra('B');
        assertEquals(1, partida1.getFallos());
        Ahorcado partida2 = new Ahorcado("BARCO");
        partida2.probarLetra('B');
        assertEquals("B____", partida2.getProgreso());
        assertEquals(0, partida2.getFallos());
    }
}