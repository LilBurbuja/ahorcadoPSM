package ahorcadoTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import ahorcado.Ahorcado;
import ahorcado.Competicion;

public class CompeticionTest {

    @Test
    public void testJugadorInicial() {
        Competicion competicion = new Competicion();
        assertEquals(1, competicion.getJugadorQueEligePalabra());
    }

    @Test
    public void testAlternanciaJugadores() {
        Competicion competicion = new Competicion();
        competicion.alternarJugadores();
        assertEquals(2, competicion.getJugadorQueEligePalabra());
        competicion.alternarJugadores();
        assertEquals(1, competicion.getJugadorQueEligePalabra());
    }

    @Test
    public void testPalabraPersonalizada() {
        Ahorcado juego = new Ahorcado("CASA");
        assertEquals("____", juego.getProgreso());
        juego.probarLetra('A');
        assertEquals("_A_A", juego.getProgreso());
    }

    @Test
    public void testReinicioPartida() {
        Ahorcado partida1 = new Ahorcado("CASA");

        partida1.probarLetra('B');
        partida1.probarLetra('A');

        assertEquals(1, partida1.getFallos());
        assertEquals("_A_A", partida1.getProgreso());

        Ahorcado partida2 = new Ahorcado("MESA");

        assertEquals(0, partida2.getFallos());
        assertEquals("____", partida2.getProgreso());
        assertFalse(partida2.haTerminado());
    }
    
    @Test
    public void testMarcadorInicial() {
        Competicion competicion = new Competicion();
        assertEquals(0, competicion.getVictorias(1));
        assertEquals(0, competicion.getVictorias(2));
        assertFalse(competicion.haTerminado());
    }
    
    @Test
    public void testVictoriaAdivinador() {
        Competicion competicion = new Competicion();
        competicion.registrarResultado(true);
        assertEquals(0, competicion.getVictorias(1));
        assertEquals(1, competicion.getVictorias(2));
    }
    
    @Test
    public void testVictoriaJugadorQueEligePalabra() {
        Competicion competicion = new Competicion();
        competicion.registrarResultado(false);
        assertEquals(1, competicion.getVictorias(1));
        assertEquals(0, competicion.getVictorias(2));
    }
    
    @Test
    public void testVictoriaTresACero() {
        Competicion competicion = new Competicion();
        competicion.registrarResultado(false);
        competicion.alternarJugadores();
        competicion.registrarResultado(true);
        competicion.alternarJugadores();
        assertFalse(competicion.haTerminado());
        competicion.registrarResultado(false);
        assertEquals(3, competicion.getVictorias(1));
        assertEquals(0, competicion.getVictorias(2));
        assertTrue(competicion.haTerminado());
    }
}
